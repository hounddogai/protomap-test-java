package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a right of use agreement and its current status. */
public final class RightOfUseAgreement {
    private String code;
    private final String label;
    private final Map<String, String> attributes;
    private final String region;
    private int updatedAt;
    private final int endsAt;
    private final boolean approved;
    private String name;
    private int capacity;
    private final int batchSize;
    private RightOfUseAgreementStatus status;

    public RightOfUseAgreement(
            String code,
            String label,
            Map<String, String> attributes,
            String region,
            int updatedAt,
            int endsAt,
            boolean approved,
            String name,
            int capacity,
            int batchSize,
            RightOfUseAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.region = region;
        this.updatedAt = updatedAt;
        this.endsAt = endsAt;
        this.approved = approved;
        this.name = name;
        this.capacity = capacity;
        this.batchSize = batchSize;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getRegion() {
        return region;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public RightOfUseAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseAgreementStatus status) {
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

    public boolean canMoveTo(RightOfUseAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RightOfUseAgreementStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RightOfUseAgreementStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RightOfUseAgreementStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "right of use agreement", code);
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

    public double effectiveTotal() {
        return Math.round(((double) endsAt + (double) updatedAt) * 100.0) / 100.0;
    }

    public RightOfUseAgreement copy() {
        return new RightOfUseAgreement(
                code,
                label,
                attributes,
                region,
                updatedAt,
                endsAt,
                approved,
                name,
                capacity,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
