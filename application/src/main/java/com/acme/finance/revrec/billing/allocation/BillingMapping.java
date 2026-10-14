package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One billing mapping, with what the planners need to act on it. */
public final class BillingMapping {
    private String code;
    private String name;
    private final int limit;
    private final Map<String, String> attributes;
    private String source;
    private String description;
    private final String channel;
    private final String region;
    private final double exposure;
    private BillingMappingStatus status;

    public BillingMapping(
            String code,
            String name,
            int limit,
            Map<String, String> attributes,
            String source,
            String description,
            String channel,
            String region,
            double exposure,
            BillingMappingStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.attributes = attributes;
        this.source = source;
        this.description = description;
        this.channel = channel;
        this.region = region;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLimit() {
        return limit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getChannel() {
        return channel;
    }

    public String getRegion() {
        return region;
    }

    public double getExposure() {
        return exposure;
    }

    public BillingMappingStatus getStatus() {
        return status;
    }

    public void setStatus(BillingMappingStatus status) {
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

    public boolean canMoveTo(BillingMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BillingMappingStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(BillingMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "billing mapping", code);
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

    public double netExposure() {
        return Math.round((exposure - (double) limit) * 100.0) / 100.0;
    }

    public BillingMapping copy() {
        return new BillingMapping(
                code,
                name,
                limit,
                attributes,
                source,
                description,
                channel,
                region,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
