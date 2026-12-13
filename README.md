# MiniPOS
A small restaurant POS app built with Kotlin.

## What works
- Loads food categories from the TheMealDB REST API (Retrofit + Gson)
- MVVM: Activity -> ViewModel -> Repository
- UI state (Loading / Success / Error) with StateFlow
- RecyclerView with ListAdapter and DiffUtil, with a Retry button

## Planned, not built yet
- Cart and bill (the data classes and total calculation exist)
- Room offline storage, order history, tablet layout
