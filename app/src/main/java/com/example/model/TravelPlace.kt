package com.example.model

import androidx.compose.ui.graphics.vector.ImageVector

enum class PlaceCategory(val title: String, val icon: String) {
    BEAUTIFUL_PLACES("Beautiful Places", "🌅"),
    ANCIENT_PLACES("Ancient Heritage", "🏛️"),
    WILDLIFE_PARKS("Wildlife Parks", "🐘")
}

data class TravelPlace(
    val id: String,
    val name: String,
    val localName: String,
    val category: PlaceCategory,
    val location: String,
    val mapX: Float, // Relative X on a 0-1 scale for native map canvas
    val mapY: Float, // Relative Y on a 0-1 scale for native map canvas
    val shortDescription: String,
    val longDescription: String,
    val imagePaths: List<String>, // Premium high-def landscape URLs
    val videoUrl: String, // Mock video URLs
    val videoTitle: String,
    val videoDuration: String,
    val videoSubtitles: List<String>, // Narrative captions
    val soundtrackName: String, // Ambient background track name
    val climate: String, // "Warm & Tropical", "Cool & Misty", etc.
    val temperature: String, // e.g. "22°C - 28°C"
    val bestTimeToVisit: String, // e.g. "January - April"
    val entranceFee: String, // e.g. "30 USD (SAARC: 15 USD)"
    val majorHighlights: List<String>,
    val virtualWalkthroughPath: List<String> // Milestones for interactive explorer walk
)

data class TravelPhrase(
    val english: String,
    val sinhala: String,
    val tamil: String,
    val category: String // "Greetings", "Shopping", "Safety"
)

object TravelData {
    val places = listOf(
        // BEAUTIFUL PLACES
        TravelPlace(
            id = "ella",
            name = "Ella",
            localName = "ඇල්ල",
            category = PlaceCategory.BEAUTIFUL_PLACES,
            location = "Badulla District, Central Highlands",
            mapX = 0.58f,
            mapY = 0.70f,
            shortDescription = "Misty mountain getaway nestled among rich green emerald tea plantations.",
            longDescription = "Ella is a gorgeous mountain town tucked into the central highlands of Sri Lanka. Visited by thousands of travelers seeking panoramic views, cloud forests, and waterfalls, Ella has a relaxed countryside vibe. Walk along the tracks of the iconic Nine Arch Bridge, hike up Ella Rock for dramatic sunrises, or breathe in the cool mountain breeze blowing across pine forests and rolling tea plantations.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1546708973-b339540b5162?auto=format&fit=crop&w=800&q=80", // Nine Arch Bridge
                "https://images.unsplash.com/photo-1590050810142-ff59573887bf?auto=format&fit=crop&w=800&q=80", // Tea hills
                "https://images.unsplash.com/photo-1543872084-c7bd3822856f?auto=format&fit=crop&w=800&q=80"  // Hills
            ),
            videoUrl = "https://example.com/videos/ella_tour.mp4",
            videoTitle = "Ella Echoes: Mountain Wanderlust",
            videoDuration = "02:45",
            videoSubtitles = listOf(
                "Ayubowan! Welcome to Ella, our mountain retreat.",
                "Here stands the British colonial Nine Arch Bridge, built strictly of stone and brick.",
                "Hear the train's horn echoing through the deep valley as it navigates the mist.",
                "Hike further up Ella Rock to catch the early golden rays washing over the tea estates."
            ),
            soundtrackName = "Hill Country Breeze & Raindrops",
            climate = "Cool & Rainy Mist",
            temperature = "15°C - 22°C",
            bestTimeToVisit = "January to May",
            entranceFee = "Free (Hikes depend on guides: ~$15)",
            majorHighlights = listOf(
                "Walk across the 99-foot tall Nine Arch Bridge",
                "Hike Little Adam's Peak & Ella Rock",
                "Explore the cascading Ravana Falls",
                "Hop on the legendary blue train from Kandy to Ella"
            ),
            virtualWalkthroughPath = listOf(
                "Ella Train Station - Start your hill country ascent",
                "Nine Arch Outlook - Watch the blue train cross the viaduct",
                "Little Adam's Peak Summit - Spectacular 360-degree overlook",
                "Ravana Caves - Trace the mythological hiding spots of Ravana"
            )
        ),
        TravelPlace(
            id = "galle_fort",
            name = "Galle Fort",
            localName = "ගාල්ල කොටුව",
            category = PlaceCategory.BEAUTIFUL_PLACES,
            location = "Galle, Southern Coast",
            mapX = 0.38f,
            mapY = 0.84f,
            shortDescription = "Colonial walled oasis meet pristine turquoise waters of the Indian Ocean.",
            longDescription = "A UNESCO World Heritage site, Galle Fort is an incredible 16th-century fortress built by the Portuguese and extensively fortified by the Dutch. Today, it stands as a bustling, romantic visual marvel packed with boutique shops, historic churches, chic cafes, and red-tiled colonial bungalows. Crimson sunsets over the Indian Ocean frame the iconic white lighthouse, making it a dream destination for beachlovers and history enthusiasts alike.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1588598126483-241048325907?auto=format&fit=crop&w=800&q=80", // Lighthouse
                "https://images.unsplash.com/photo-1563182631-c9f28d84a7e9?auto=format&fit=crop&w=800&q=80", // Galle ramparts
                "https://images.unsplash.com/photo-1542856391-010fb87dcfed?auto=format&fit=crop&w=800&q=80"  // Sea ramparts
            ),
            videoUrl = "https://example.com/videos/galle_tour.mp4",
            videoTitle = "Sunset Ramparts: Stories of Galle",
            videoDuration = "03:10",
            videoSubtitles = listOf(
                "Welcome to Galle Fort, where historic stones meet crushing waves.",
                "Behold the Galle Lighthouse, standing tall as a beacon since 1939.",
                "Locals gather on the grass-covered ramparts to play cricket and fly kites.",
                "Step inside narrow cobblestone streets brimming with spice markets and Dutch architecture."
            ),
            soundtrackName = "Ocean Waves & Evening Seagulls",
            climate = "Warm, Tropical Breeze",
            temperature = "27°C - 31°C",
            bestTimeToVisit = "November to April",
            entranceFee = "Free to Explore",
            majorHighlights = listOf(
                "Sunset stroll on the massive Dutch Ramparts",
                "Capture photos at the historic Galle Lighthouse",
                "Visit the Maritime Archaeology Museum",
                "Sip tea in cobblestone streets with Dutch colonial architecture"
            ),
            virtualWalkthroughPath = listOf(
                "Main Bastion Gate - Enter the massive earth-and-stone fortress",
                "Dutch Reformed Church - Walk through tombs dating back to 1755",
                "Pedlar Street - Shop from local gem traders & artisan designers",
                "Lighthouse Point - Watch the sunset over the deep Indian Ocean"
            )
        ),
        TravelPlace(
            id = "trinco",
            name = "Trincomalee",
            localName = "ත්‍රිකුණාමලය",
            category = PlaceCategory.BEAUTIFUL_PLACES,
            location = "Trincomalee District, Northeast Coast",
            mapX = 0.65f,
            mapY = 0.42f,
            shortDescription = "Pristine white sands, vibrant Hindu temples, and legendary marine safaris.",
            longDescription = "Trincomalee, sitting on one of the world's finest deep-water natural harbors, is a spiritual and coastal sanctuary. Famous for Nilaveli Beach, the sacred Koneswaram Temple perched on a sheer cliff drops, and whale-watching ports. Take a short boat ride to Pigeon Island National Park to snorkel with blacktip reef sharks, green sea turtles, and colorful coral gardens.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1568849676085-51415703900f?auto=format&fit=crop&w=800&q=80", // Snorkeling/Beach
                "https://images.unsplash.com/photo-1528127269322-539801943592?auto=format&fit=crop&w=800&q=80", // Coastal temple
                "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=800&q=80"  // Beach
            ),
            videoUrl = "https://example.com/videos/trinco_tour.mp4",
            videoTitle = "Azure Whales & Cliffside Chants",
            videoDuration = "02:30",
            videoSubtitles = listOf(
                "Welcome to Trincomalee, a historic harbor and coast of gold.",
                "Here, Koneswaram Temple towers directly above Swami Rock monument.",
                "Watch the great Blue Whales breaching gently in the deep Indian ocean.",
                "Submerge under Pigeon Island reef to capture colorful underwater marine life."
            ),
            soundtrackName = "Coral Reef Echoes & Gentle Surf",
            climate = "Hot, Sunny & Coastal",
            temperature = "29°C - 33°C",
            bestTimeToVisit = "May to October",
            entranceFee = "Pigeon Island Permit: $10 + Boat ($15)",
            majorHighlights = listOf(
                "Visit the clifftop Koneswaram Temple (Temple of a Thousand Pillars)",
                "Snorkel with sharks at Pigeon Island National Park",
                "Unwind on the silky soft sand of Nilaveli Beach",
                "Witness Blue Whales on a deep sea cruise of the harbor"
            ),
            virtualWalkthroughPath = listOf(
                "Fort Frederick - Pass grazing deer inside the British fort walls",
                "Koneswaram Temple - Breathe in incense while gazing into the blue gulf",
                "Nilaveli Beach Coast - Sunset boat embarkation",
                "Pigeon Island Sanctuary - Dive into translucent shallow coral waters"
            )
        ),

        // ANCIENT PLACES
        TravelPlace(
            id = "sigiriya",
            name = "Sigiriya",
            localName = "සීගිරිය",
            category = PlaceCategory.ANCIENT_PLACES,
            location = "Matale District, Central Province",
            mapX = 0.52f,
            mapY = 0.48f,
            shortDescription = "Behold the 8th Wonder: A 5th-century royal fortress floating atop a 200m rock.",
            longDescription = "Sigiriya, the Lion Rock, is a stunning 200-meter-tall monolith transformed into a secure fortress-palace complex by King Kashyapa in 477 AD. Girdled by expansive water gardens, hydraulic fountains, and artistic defensive moats. Ascend via the sheer staircase, marveling at the vibrant Sigiriya Frescoes painted inside caverns, the mirror wall reflecting centuries of visitor poetry, and the colossal lion paw stone gates guarding the final path to the summit palace ruins.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1586861635167-e5223aadc9fe?auto=format&fit=crop&w=800&q=80", // Sigiriya Rock Overview
                "https://images.unsplash.com/photo-1544735716-392fe2489ffa?auto=format&fit=crop&w=800&q=80", // Step ascent
                "https://images.unsplash.com/photo-1588598126483-241048325907?auto=format&fit=crop&w=800&q=80"  // Ancient green gardens
            ),
            videoUrl = "https://example.com/videos/sigiriya_tour.mp4",
            videoTitle = "Kashyapa's Kingdom: Sky Palace Tour",
            videoDuration = "03:45",
            videoSubtitles = listOf(
                "Behold Sigiriya, raising majestically out of the dense central plains.",
                "Our journey begins at the perfectly symmetrical, ancient Water Gardens.",
                "Climb up the spiraling staircase to find the beautiful royal fresco maidens.",
                "Pass through the massive stone Lion's Paws, guarding the final vertical climb."
            ),
            soundtrackName = "Forest Cicadas & Ancient Flutes",
            climate = "Warm, Semi-arid & Sunny",
            temperature = "26°C - 32°C",
            bestTimeToVisit = "January to September",
            entranceFee = "30 USD (SAARC: 15 USD)",
            majorHighlights = listOf(
                "Ascend 1,200 steps to the summit royal palace ruins",
                "Marvel at the vibrant 1,500-year-old Sigiriya Frescoes",
                "Observe the hydraulic engineering of the Royal Water Gardens",
                "Climb through the giant carved stone Lion's Paws"
            ),
            virtualWalkthroughPath = listOf(
                "Ancient Moat & Outer ramparts - Deep moat defenses surrounding the base",
                "Symmetrical Water Gardens - Experience real ancient gravity-fed water fountains",
                "Fresco Cliff Cave - Gaze at ancient color frescoes preserved from rain",
                "The Mirror Wall - Read historical graffiti left by travellers long ago",
                "Lion Terrace - Pass the monumental paws of the brick lion statue",
                "Summit Plateau - Stand over Kashyapa's pool overlooking endless jungles"
            )
        ),
        TravelPlace(
            id = "polonnaruwa",
            name = "Polonnaruwa",
            localName = "පොළොන්නරුව",
            category = PlaceCategory.ANCIENT_PLACES,
            location = "Polonnaruwa District, North Central Province",
            mapX = 0.58f,
            mapY = 0.49f,
            shortDescription = "Ruins of a medieval garden capital with giant stone Buddhas carved from granite.",
            longDescription = "Established in the 10th century, Polonnaruwa became Sri Lanka’s second historical capital. Famed for its monumental reservoirs (like the sea-like Parakrama Samudra), perfectly planned circular shrines (Vatadage), and the peerless Gal Vihara, where four giant figures of Lord Buddha are carved directly into dry grey granite cliffs. Bicycling through these shaded ruins alongside monkeys is an ancient adventure.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1590050810142-ff59573887bf?auto=format&fit=crop&w=800&q=80", // Ancient ruins
                "https://images.unsplash.com/photo-1544735716-392fe2489ffa?auto=format&fit=crop&w=800&q=80", // Stone carvings
                "https://images.unsplash.com/photo-1546708973-b339540b5162?auto=format&fit=crop&w=800&q=80"  // Shutes and pillars
            ),
            videoUrl = "https://example.com/videos/polonnaruwa_tour.mp4",
            videoTitle = "Gal Vihara: Carved in Stone Heritage",
            videoDuration = "02:50",
            videoSubtitles = listOf(
                "Welcome to Polonnaruwa, our ancient medieval citadel.",
                "Here stands the Vatadage, designed with elaborate circular stone walls and guard stones.",
                "Behold the Gal Vihara, displaying four peerless Buddha sculptures carved into one granite slab.",
                "We ride bicycles across massive ancient irrigation canals built by great kings."
            ),
            soundtrackName = "Drylands Peacock Calls & Wind Chimes",
            climate = "Warm, Dry & Breezy",
            temperature = "28°C - 34°C",
            bestTimeToVisit = "January to September",
            entranceFee = "30 USD (SAARC: 15 USD)",
            majorHighlights = listOf(
                "Gaze at the four giant stone statues of Gal Vihara",
                "Walk the circular stone walls of the Sacred Quadrangle (Vatadage)",
                "Bicycle through tree-shaded brick palace estates",
                "Learn about King Parakramabahu's massive inland sea"
            ),
            virtualWalkthroughPath = listOf(
                "Royal Palace Complex - Explore the seven-story brick ruins of Parakramabahu",
                "The Sacred Quadrangle (Vatadage) - Beautiful steps decorated with moonsand and dragons",
                "Rankot Vihara - A massive brick stupa 55m high rising above the trees",
                "Gal Vihara Granite Sanctuary - Silent meditation facing the colossal statues"
            )
        ),
        TravelPlace(
            id = "kandy_temple",
            name = "Temple of the Tooth",
            localName = "ශ්‍රී දළදා මාළිගාව",
            category = PlaceCategory.ANCIENT_PLACES,
            location = "Kandy, Central Highlands",
            mapX = 0.51f,
            mapY = 0.62f,
            shortDescription = "The golden-canopied temple housing the sacred relic of the tooth of Buddha.",
            longDescription = "Tucked along the scenic Kandy Lake, the Sri Dalada Maligawa is the spiritual heartbeat of Sri Lanka. It houses the sacred tooth relic of the Gautama Buddha, which has symbolised the dynamic right of sovereignty for ancient kings. The temple exhibits exquisite Kandyan architecture—carved ivory doors, colorful ceiling murals, wood carvings, and a shining golden roof visible over Kandy's misty lake.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1625034781431-7e8ec20ced05?auto=format&fit=crop&w=800&q=80", // Kandy Lake / Temple outer view
                "https://images.unsplash.com/photo-1547989453-11e67ffb3885?auto=format&fit=crop&w=800&q=80", // Kandy hills
                "https://images.unsplash.com/photo-1588598126483-241048325907?auto=format&fit=crop&w=800&q=80"  // Kandyan arches
            ),
            videoUrl = "https://example.com/videos/kandy_tour.mp4",
            videoTitle = "Sacred Drumbeats: Inside Dalada Maligawa",
            videoDuration = "03:00",
            videoSubtitles = listOf(
                "We walk into Kandy, the royal mountain capital of Sri Lanka.",
                "The evening holds the Hewisi drumming session inside the main chamber.",
                "Here lie the gold shrines harboring the sacred tooth relic.",
                "Light a jasmine flowers offering lamp to experience our absolute peace."
            ),
            soundtrackName = "Hewisi Drumbeats & Temple Bells",
            climate = "Cool, Gentle Highlands",
            temperature = "20°C - 26°C",
            bestTimeToVisit = "July to August (during Esala Perahera festival)",
            entranceFee = "6 USD to 10 USD (Free for worshipers)",
            majorHighlights = listOf(
                "Witness traditional morning and evening Hewisi drumming ceremonies",
                "Marvel at the Golden Canopy shielding the sacred relic",
                "Walk Kandy Lake as mist descends from hills",
                "Explore the Octagon pavilion (Pattirippuwa)"
            ),
            virtualWalkthroughPath = listOf(
                "Kandy Lake Path - Walk along the decorative cloud walls ('Walakulu Bemma')",
                "Entrance Tunnel (Ambarawa) - Admire ancient Kandyan floral fresco ceilings",
                "Hewisi Drumming Hall - Vibrating drum beats during the daily puja hours",
                "Outer relic chamber - Place white jasmine blossoms at the golden altar"
            )
        ),

        // WILDLIFE PARKS
        TravelPlace(
            id = "yala",
            name = "Yala National Park",
            localName = "යාල ජාතික වනෝද්‍යානය",
            category = PlaceCategory.WILDLIFE_PARKS,
            location = "Hambantota District, Southeast Coast",
            mapX = 0.68f,
            mapY = 0.78f,
            shortDescription = "One of the world's highest density spots for wild, majestic leopards.",
            longDescription = "A pristine arid ecosystem bordering the Indian Ocean, Yala is Sri Lanka's premier wildlife sanctuary. Spanning across dense shrublands, sandy beaches, lagoons, and rocky outcrops, Yala is world-famous for harboring the elusive Sri Lankan Leopard (Panthera pardus kotiya). Witness golden herds of spotted deer, massive bull elephants, peacocks displaying bright plumage, and sloths bathing in muddy lakes.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=800&q=80", // Leopard / Wild Safari
                "https://images.unsplash.com/photo-1502082553048-f009c37129b9?auto=format&fit=crop&w=800&q=80", // Safari Jeep
                "https://images.unsplash.com/photo-1549488344-1f9b8d2bd1f3?auto=format&fit=crop&w=800&q=80"  // Beach on Yala boundary
            ),
            videoUrl = "https://example.com/videos/yala_tour.mp4",
            videoTitle = "Yala Patrol: Realm of the Leopard",
            videoDuration = "03:15",
            videoSubtitles = listOf(
                "Before sunrise, open safaris depart into Yala's dry savannahs.",
                "Look closely at the rocky boulders. A leopard is scanning its hunting ground.",
                "Tusker elephants pass the salty lagoons where crocodiles rest.",
                "At midday, Yala's golden coast meets the crushing, wild ocean shore."
            ),
            soundtrackName = "Jungle Bird Songs & Safari Engines",
            climate = "Arid, Hot & Sunny",
            temperature = "28°C - 34°C",
            bestTimeToVisit = "February to June (Dry season for leopard sightings)",
            entranceFee = "Jeep Safari (Shared: ~$40) + Park Ticket: ~$25",
            majorHighlights = listOf(
                "Spot big cats in the dense scrub forest",
                "Track grey langurs, jackals, and wild tuskers",
                "Observe rare birds nesting around saltwater lagoons",
                "Picnic safely on the remote beach near Patanangala Rock"
            ),
            virtualWalkthroughPath = listOf(
                "Palatupana Gate - Early morning queue of open-air 4x4 jeeps",
                "Butthawa Lagoon - Crocodiles basking on muddy warm banks",
                "Kotadasa Rocks - Peak leopard scanning country",
                "Patanangala Beach - Step off the jeep to breathe refreshing ocean gusts"
            )
        ),
        TravelPlace(
            id = "udawalawe",
            name = "Udawalawe National Park",
            localName = "උඩවලව ජාතික වනෝද්‍යානය",
            category = PlaceCategory.WILDLIFE_PARKS,
            location = "Ratnapura & Monaragala Districts, South",
            mapX = 0.54f,
            mapY = 0.74f,
            shortDescription = "Guaranteed wild elephant sightings and heart-melting baby elephant feedings.",
            longDescription = "Udawalawe is a sanctuary that resembles East African game reserves, featuring wide-open grasslands, reservoir marshes, and dry scrub. It is famous for its thriving population of more than 500 wild Sri Lankan Elephants which roam in large family herds. Explore the Elephant Transit Home nearby, where orphaned calves are nurtured, bottle-fed, and rehabilitated to return to the wild.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1557008075-7f2c5efa4cfd?auto=format&fit=crop&w=800&q=80", // Elephants walking
                "https://images.unsplash.com/photo-1561731216-c3a4d99437d5?auto=format&fit=crop&w=800&q=80", // Elephant close up
                "https://images.unsplash.com/photo-1543872084-c7bd3822856f?auto=format&fit=crop&w=800&q=80"  // Open plains
            ),
            videoUrl = "https://example.com/videos/udawalawe_tour.mp4",
            videoTitle = "Elephant Haven: Udawalawe Safari",
            videoDuration = "02:40",
            videoSubtitles = listOf(
                "Welcome to Udawalawe, home of our grand, roaming giant giants.",
                "Here, elephants gather around the water margins to bathe and swim.",
                "Watch the adorable orphan baby elephants race eagerly for milk hour at the shelter.",
                "The massive reservoir acts as a lifeline for storks, pelicans, and wild buffaloes."
            ),
            soundtrackName = "Elephant Trumpets & Fresh Wetland Ripples",
            climate = "Warm & Grassland Tropical",
            temperature = "27°C - 33°C",
            bestTimeToVisit = "May to September (Dry season gathers herds in reservoirs)",
            entranceFee = "Park Ticket: ~$20 + Elephant Transit Home feed: $5",
            majorHighlights = listOf(
                "Observe herds of 15-20 elephants feeding in open grassy meadows",
                "Witness orphan baby elephant bottle-feeding at the Transit Home",
                "Spot water monitors, eagles, and painted storks by the lake",
                "Scenic views of the majestic Kalthota mountain range backdrop"
            ),
            virtualWalkthroughPath = listOf(
                "Grassland Track - Spot massive elephant families bathing in grasslands",
                "Udawalawe Reservoir - Watch waterbirds and wild water buffaloes swimming",
                "Orphan Transit Home - Watch baby elephants gulping milk and taking mud baths",
                "Teak Forest Border - Observe eagles soaring above green teak tree canopies"
            )
        ),
        TravelPlace(
            id = "wilpattu",
            name = "Wilpattu National Park",
            localName = "විල්පත්තුව ජාතික වනෝද්‍යානය",
            category = PlaceCategory.WILDLIFE_PARKS,
            location = "Anuradhapura District, Northwest Plains",
            mapX = 0.40f,
            mapY = 0.38f,
            shortDescription = "The tranquil sanctuary of natural sand-rimmed rain-water lakes and sloth bears.",
            longDescription = "Wilpattu is Sri Lanka’s largest and oldest national park. It is highly unique for its abundance of 'Villus'—basin-like rainwater lakes bordered by pristine white sands. Known for incredible density of leopards, barking deer, giant marsh crocodiles, and the iconic furry Sri Lankan Sloth Bear. Shrouded in deep, dense, ancient dry-zone forests, Wilpattu provides a deeply serene, uncrowded safari experience.",
            imagePaths = listOf(
                "https://images.unsplash.com/photo-1502082553048-f009c37129b9?auto=format&fit=crop&w=800&q=80", // Jungle park
                "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=800&q=80", // Sloth bear/Leopard country
                "https://images.unsplash.com/photo-1549488344-1f9b8d2bd1f3?auto=format&fit=crop&w=800&q=80"  // Wild wilderness lake
            ),
            videoUrl = "https://example.com/videos/wilpattu_tour.mp4",
            videoTitle = "Echoes of the Villu Lakes",
            videoDuration = "03:00",
            videoSubtitles = listOf(
                "Welcome to Wilpattu, the kingdom of secret wilderness lakes.",
                "Quiet jeeps crawl through dense forest borders toward sandy rain lakes called Villus.",
                "Out of the forest emerges a Sloth Bear seeking fresh sweet honey fruit.",
                "Egrets and pintail ducks cruise clean sand-rimmed lakes under the golden breeze."
            ),
            soundtrackName = "Deep Forest Whispers & Bear Rustles",
            climate = "Dry Climate Forest",
            temperature = "28°C - 33°C",
            bestTimeToVisit = "February to October",
            entranceFee = "Park Ticket: ~$22 + Jeep booking: $45",
            majorHighlights = listOf(
                "Spot the rare, shaggy Sri Lankan Sloth Bear",
                "Observe tranquil wildlife gathered at remote white-sand Villu Lakes",
                "Peaceful, quiet trails far from Yala's heavy safari crowds",
                "Explore ancient historical palace ruins hidden deep in the park"
            ),
            virtualWalkthroughPath = listOf(
                "Kokkari Villu - High-contrast white sandy banks hosting local bird flocks",
                "Kanjuran Villu - Deep pool sanctuary where leopards drink water at dusk",
                "Kudrimalai Point - Clifftop landing where Prince Vijaya landed in 543 BC",
                "Dense Scrub Path - Walk the red-soil forest trail hunting for sloth bears"
            )
        )
    )

    val phrases = listOf(
        TravelPhrase("Hello / Welcome", "Ayubowan (ආයුබෝවන්)", "Vanakkam (வணக்கம்)", "Greetings"),
        TravelPhrase("Thank you", "Istuti (ස්තූතියි)", "Nandri (நன்றி)", "Greetings"),
        TravelPhrase("How much is this?", "Meka kiyada? (මේක කීයද?)", "Idhu evalavu? (இது எவ்வளவு?)", "Shopping"),
        TravelPhrase("Too expensive!", "Gana vadi! (ගණන් වැඩී!)", "Vilai adhigam! (விலை அதிகம்!)", "Shopping"),
        TravelPhrase("Yes", "Ow (ඔව්)", "Aama (ஆம்)", "Greetings"),
        TravelPhrase("No", "Nahe (නැහැ)", "Illai (இல்லை)", "Greetings"),
        TravelPhrase("Where is the toilet?", "Wasi kiliya koheda? (වැසිකිලිය කොහෙද?)", "Kalipparai engu ulladhu? (கழிப்பறை எங்கு உள்ளது?)", "Safety"),
        TravelPhrase("Help me!", "Udav karanna! (උදව් කරන්න!)", "Enakku udhavungal! (எனக்கு உதவுங்கள்!)", "Safety"),
        TravelPhrase("Water", "Wathura (වතුර)", "Thanneer (தண்ணீர்)", "Safety"),
        TravelPhrase("Very delicious", "Hari rasai (හරි රහයි)", "Prasidhdha rusi (மிகவும் சுவை)", "Shopping")
    )
}
