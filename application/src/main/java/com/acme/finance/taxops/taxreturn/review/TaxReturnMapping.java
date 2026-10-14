package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One tax return mapping, with what the planners need to act on it. */
public final class TaxReturnMapping {
    private String code;
    private final String label;
    private final String name;
    private final double weight;
    private final boolean pinned;
    private String country;
    private int updatedAt;
    private final double budget;
    private final boolean active;
    private int version;
    private final List<String> tags;
    private TaxReturnMappingStatus status;

    public TaxReturnMapping(
            String code,
            String label,
            String name,
            double weight,
            boolean pinned,
            String country,
            int updatedAt,
            double budget,
            boolean active,
            int version,
            List<String> tags,
            TaxReturnMappingStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.weight = weight;
        this.pinned = pinned;
        this.country = country;
        this.updatedAt = updatedAt;
        this.budget = budget;
        this.active = active;
        this.version = version;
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

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isActive() {
        return active;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public List<String> getTags() {
        return tags;
    }

    public TaxReturnMappingStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnMappingStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == TaxReturnMappingStatus.REJECTED || next == TaxReturnMappingStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == TaxReturnMappingStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "tax return mapping", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedValue() {
        return Math.round((budget + weight) * 100.0) / 100.0;
    }

    public TaxReturnMapping copy() {
        return new TaxReturnMapping(
                code,
                label,
                name,
                weight,
                pinned,
                country,
                updatedAt,
                budget,
                active,
                version,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
