package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rolling lease preference. Its code is unique within a tenant. */
public final class RollingLeasePreference {
    private final String code;
    private final String title;
    private final int graceDays;
    private final String checksum;
    private final double exposure;
    private final double weight;
    private final int limit;
    private final Map<String, String> attributes;
    private final String name;
    private final double ceiling;
    private RollingLeasePreferenceStatus status;

    public RollingLeasePreference(
            String code,
            String title,
            int graceDays,
            String checksum,
            double exposure,
            double weight,
            int limit,
            Map<String, String> attributes,
            String name,
            double ceiling,
            RollingLeasePreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.checksum = checksum;
        this.exposure = exposure;
        this.weight = weight;
        this.limit = limit;
        this.attributes = attributes;
        this.name = name;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getExposure() {
        return exposure;
    }

    public double getWeight() {
        return weight;
    }

    public int getLimit() {
        return limit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public RollingLeasePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RollingLeasePreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingLeasePreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingLeasePreferenceStatus.PENDING || next == RollingLeasePreferenceStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RollingLeasePreferenceStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingLeasePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling lease preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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
        return Math.round(ceiling * weight * 100.0) / 100.0;
    }

    public RollingLeasePreference copy() {
        return new RollingLeasePreference(
                code,
                title,
                graceDays,
                checksum,
                exposure,
                weight,
                limit,
                attributes,
                name,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
