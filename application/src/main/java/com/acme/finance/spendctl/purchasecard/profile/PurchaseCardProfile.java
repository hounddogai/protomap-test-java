package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A purchase card profile. Its code is unique within a tenant. */
public final class PurchaseCardProfile {
    private String code;
    private String label;
    private final int batchSize;
    private final double discount;
    private final int priority;
    private int endsAt;
    private final String phone;
    private final Map<String, String> attributes;
    private String externalRef;
    private final boolean active;
    private final int sequence;
    private PurchaseCardProfileStatus status;

    public PurchaseCardProfile(
            String code,
            String label,
            int batchSize,
            double discount,
            int priority,
            int endsAt,
            String phone,
            Map<String, String> attributes,
            String externalRef,
            boolean active,
            int sequence,
            PurchaseCardProfileStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.discount = discount;
        this.priority = priority;
        this.endsAt = endsAt;
        this.phone = phone;
        this.attributes = attributes;
        this.externalRef = externalRef;
        this.active = active;
        this.sequence = sequence;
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

    public int getBatchSize() {
        return batchSize;
    }

    public double getDiscount() {
        return discount;
    }

    public int getPriority() {
        return priority;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getPhone() {
        return phone;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public boolean isActive() {
        return active;
    }

    public int getSequence() {
        return sequence;
    }

    public PurchaseCardProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardProfileStatus status) {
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

    public boolean canMoveTo(PurchaseCardProfileStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PurchaseCardProfileStatus.DRAINING;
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
                return next == PurchaseCardProfileStatus.DRAINING || next == PurchaseCardProfileStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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

    public double projectedVolume() {
        return Math.round(((double) sequence + (double) endsAt) * 100.0) / 100.0;
    }

    public PurchaseCardProfile copy() {
        return new PurchaseCardProfile(
                code,
                label,
                batchSize,
                discount,
                priority,
                endsAt,
                phone,
                attributes,
                externalRef,
                active,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
