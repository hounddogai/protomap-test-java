package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.text.Text;

/** One purchase card mapping, with what the planners need to act on it. */
public final class PurchaseCardMapping {
    private String code;
    private String label;
    private int windowDays;
    private int createdAt;
    private final double fxRate;
    private final String contactEmail;
    private final double ratio;
    private final int limit;
    private final boolean approved;
    private PurchaseCardMappingStatus status;

    public PurchaseCardMapping(
            String code,
            String label,
            int windowDays,
            int createdAt,
            double fxRate,
            String contactEmail,
            double ratio,
            int limit,
            boolean approved,
            PurchaseCardMappingStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.fxRate = fxRate;
        this.contactEmail = contactEmail;
        this.ratio = ratio;
        this.limit = limit;
        this.approved = approved;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getRatio() {
        return ratio;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isApproved() {
        return approved;
    }

    public PurchaseCardMappingStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardMappingStatus status) {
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

    public boolean canMoveTo(PurchaseCardMappingStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PurchaseCardMappingStatus.RESOLVED || next == PurchaseCardMappingStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PurchaseCardMappingStatus.RESOLVED || next == PurchaseCardMappingStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == PurchaseCardMappingStatus.REOPENED || next == PurchaseCardMappingStatus.ARCHIVED;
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

    public void moveTo(PurchaseCardMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "purchase card mapping", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) createdAt - ratio) * 100.0) / 100.0;
    }

    public PurchaseCardMapping copy() {
        return new PurchaseCardMapping(
                code,
                label,
                windowDays,
                createdAt,
                fxRate,
                contactEmail,
                ratio,
                limit,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
