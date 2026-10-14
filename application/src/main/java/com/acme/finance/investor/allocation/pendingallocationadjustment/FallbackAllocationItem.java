package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One fallback allocation item, with what the planners need to act on it. */
public final class FallbackAllocationItem {
    private String code;
    private String name;
    private final double cost;
    private final List<String> tags;
    private final double fxRate;
    private final Map<String, String> attributes;
    private final int capacity;
    private String timezone;
    private final int graceDays;
    private FallbackAllocationItemStatus status;

    public FallbackAllocationItem(
            String code,
            String name,
            double cost,
            List<String> tags,
            double fxRate,
            Map<String, String> attributes,
            int capacity,
            String timezone,
            int graceDays,
            FallbackAllocationItemStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.tags = tags;
        this.fxRate = fxRate;
        this.attributes = attributes;
        this.capacity = capacity;
        this.timezone = timezone;
        this.graceDays = graceDays;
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

    public double getCost() {
        return cost;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFxRate() {
        return fxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public FallbackAllocationItemStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackAllocationItemStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackAllocationItemStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackAllocationItemStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == FallbackAllocationItemStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackAllocationItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback allocation item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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

    public double adjustedTotal() {
        return Math.round((fxRate + (double) graceDays) * 100.0) / 100.0;
    }

    public FallbackAllocationItem copy() {
        return new FallbackAllocationItem(
                code,
                name,
                cost,
                tags,
                fxRate,
                attributes,
                capacity,
                timezone,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
