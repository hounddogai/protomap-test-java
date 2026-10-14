package com.acme.finance.regreport.template.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback template manifests. Empty fields match all. */
public record FallbackTemplateManifestQuery(String channel, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(FallbackTemplateManifest item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackTemplateManifest> apply(List<FallbackTemplateManifest> items) {
        List<FallbackTemplateManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
