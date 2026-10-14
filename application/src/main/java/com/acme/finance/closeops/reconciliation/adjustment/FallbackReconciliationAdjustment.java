package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a fallback reconciliation adjustment and its current status. */
public final class FallbackReconciliationAdjustment {
    private String code;
    private String label;
    private final double exposure;
    private String externalRef;
    private final double approvalLimit;
    private final int attempts;
    private final boolean archived;
    private String contactEmail;
    private final Map<String, String> attributes;
    private final String channel;
    private final boolean pinned;
    private FallbackReconciliationAdjustmentStatus status;

    public FallbackReconciliationAdjustment(
            String code,
            String label,
            double exposure,
            String externalRef,
            double approvalLimit,
            int attempts,
            boolean archived,
            String contactEmail,
            Map<String, String> attributes,
            String channel,
            boolean pinned,
            FallbackReconciliationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.externalRef = externalRef;
        this.approvalLimit = approvalLimit;
        this.attempts = attempts;
        this.archived = archived;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.channel = channel;
        this.pinned = pinned;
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

    public double getExposure() {
        return exposure;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isPinned() {
        return pinned;
    }

    public FallbackReconciliationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackReconciliationAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackReconciliationAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackReconciliationAdjustmentStatus.COMPLETED || next == FallbackReconciliationAdjustmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FallbackReconciliationAdjustmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackReconciliationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback reconciliation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double effectiveValue() {
        return Math.round(approvalLimit * exposure * 100.0) / 100.0;
    }

    public FallbackReconciliationAdjustment copy() {
        return new FallbackReconciliationAdjustment(
                code,
                label,
                exposure,
                externalRef,
                approvalLimit,
                attempts,
                archived,
                contactEmail,
                attributes,
                channel,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
