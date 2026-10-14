package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A global plan version preference. Its code is unique within a tenant. */
public final class GlobalPlanVersionPreference {
    private String code;
    private final String name;
    private String description;
    private final int retries;
    private final int batchSize;
    private final double amount;
    private final List<String> tags;
    private String externalRef;
    private final Map<String, String> attributes;
    private double maximum;
    private final double score;
    private GlobalPlanVersionPreferenceStatus status;

    public GlobalPlanVersionPreference(
            String code,
            String name,
            String description,
            int retries,
            int batchSize,
            double amount,
            List<String> tags,
            String externalRef,
            Map<String, String> attributes,
            double maximum,
            double score,
            GlobalPlanVersionPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.retries = retries;
        this.batchSize = batchSize;
        this.amount = amount;
        this.tags = tags;
        this.externalRef = externalRef;
        this.attributes = attributes;
        this.maximum = maximum;
        this.score = score;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getRetries() {
        return retries;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getAmount() {
        return amount;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getScore() {
        return score;
    }

    public GlobalPlanVersionPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPlanVersionPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalPlanVersionPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalPlanVersionPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global plan version preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global plan version preference", code);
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

    public double projectedLoad() {
        return Math.round((score + (double) batchSize) * 100.0) / 100.0;
    }

    public GlobalPlanVersionPreference copy() {
        return new GlobalPlanVersionPreference(
                code,
                name,
                description,
                retries,
                batchSize,
                amount,
                tags,
                externalRef,
                attributes,
                maximum,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
