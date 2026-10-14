package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A liquidity rollup as the liquidity team keeps it. */
public final class LiquidityRollup {
    private final String code;
    private final String name;
    private final List<String> tags;
    private final Map<String, String> attributes;
    private final int priority;
    private final String locale;
    private LiquidityRollupStatus status;

    public LiquidityRollup(
            String code,
            String name,
            List<String> tags,
            Map<String, String> attributes,
            int priority,
            String locale,
            LiquidityRollupStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.attributes = attributes;
        this.priority = priority;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getPriority() {
        return priority;
    }

    public String getLocale() {
        return locale;
    }

    public LiquidityRollupStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityRollupStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LiquidityRollupStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "liquidity rollup", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return (double) priority;
    }

    public LiquidityRollup copy() {
        return new LiquidityRollup(code, name, tags, attributes, priority, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
