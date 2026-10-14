package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One deferral mapping, with what the planners need to act on it. */
public final class DeferralMapping {
    private final String code;
    private String label;
    private final List<String> tags;
    private final int quantity;
    private final double exposure;
    private int updatedAt;
    private String externalRef;
    private DeferralMappingStatus status;

    public DeferralMapping(
            String code,
            String label,
            List<String> tags,
            int quantity,
            double exposure,
            int updatedAt,
            String externalRef,
            DeferralMappingStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.quantity = quantity;
        this.exposure = exposure;
        this.updatedAt = updatedAt;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getExposure() {
        return exposure;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public DeferralMappingStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralMappingStatus status) {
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

    public boolean canMoveTo(DeferralMappingStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == DeferralMappingStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == DeferralMappingStatus.REOPENED || next == DeferralMappingStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == DeferralMappingStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DeferralMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round(exposure * (double) updatedAt * 100.0) / 100.0;
    }

    public DeferralMapping copy() {
        return new DeferralMapping(code, label, tags, quantity, exposure, updatedAt, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
