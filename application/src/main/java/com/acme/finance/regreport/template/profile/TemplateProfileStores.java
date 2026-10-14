package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateProfileStores {
    private TemplateProfileStores() {}

    public static TemplateProfileStore newMemoryTemplateProfileStore() {
        return new MemoryTemplateProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateProfileStore newCachedTemplateProfileStore(TemplateProfileStore inner, int ttl, Clock clock) {
        return new CachedTemplateProfileStore(inner, Caches.<TemplateProfile>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TemplateProfile> findTemplateProfiles(TemplateProfileStore store, TemplateProfileQuery query) {
        return query.apply(store.list());
    }
}
