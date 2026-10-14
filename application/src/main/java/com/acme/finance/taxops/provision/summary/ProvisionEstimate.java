package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One provision estimate, with what the planners need to act on it. */
public final class ProvisionEstimate {
    private String code;
    private String label;
    private final String fiscalPeriod;
    private final int retries;
    private final Map<String, String> attributes;
    private int endsAt;
    private final List<String> tags;
    private ProvisionEstimateStatus status;

    public ProvisionEstimate(
            String code,
            String label,
            String fiscalPeriod,
            int retries,
            Map<String, String> attributes,
            int endsAt,
            List<String> tags,
            ProvisionEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.retries = retries;
        this.attributes = attributes;
        this.endsAt = endsAt;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getRetries() {
        return retries;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public ProvisionEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ProvisionEstimateStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ProvisionEstimateStatus.DRAINING || next == ProvisionEstimateStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ProvisionEstimateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double effectiveVolume() {
        return Math.round(((double) retries + (double) endsAt) * 100.0) / 100.0;
    }

    public ProvisionEstimate copy() {
        return new ProvisionEstimate(code, label, fiscalPeriod, retries, attributes, endsAt, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
