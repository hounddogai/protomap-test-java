package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A primary provision segment. Its code is unique within a tenant. */
public final class PrimaryProvisionSegment {
    private final String code;
    private final String title;
    private int createdAt;
    private final Map<String, String> attributes;
    private final String locale;
    private final String region;
    private PrimaryProvisionSegmentStatus status;

    public PrimaryProvisionSegment(
            String code,
            String title,
            int createdAt,
            Map<String, String> attributes,
            String locale,
            String region,
            PrimaryProvisionSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.attributes = attributes;
        this.locale = locale;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLocale() {
        return locale;
    }

    public String getRegion() {
        return region;
    }

    public PrimaryProvisionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryProvisionSegmentStatus status) {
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

    public boolean canMoveTo(PrimaryProvisionSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PrimaryProvisionSegmentStatus.IN_REVIEW || next == PrimaryProvisionSegmentStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == PrimaryProvisionSegmentStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PrimaryProvisionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary provision segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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
        return (double) createdAt;
    }

    public PrimaryProvisionSegment copy() {
        return new PrimaryProvisionSegment(code, title, createdAt, attributes, locale, region, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
