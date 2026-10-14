package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.text.Text;

/** A global deferral batch. Its code is unique within a tenant. */
public final class GlobalDeferralBatch {
    private final String code;
    private String label;
    private final boolean visible;
    private final String contactEmail;
    private String segment;
    private int updatedAt;
    private int startsAt;
    private final String fiscalPeriod;
    private GlobalDeferralBatchStatus status;

    public GlobalDeferralBatch(
            String code,
            String label,
            boolean visible,
            String contactEmail,
            String segment,
            int updatedAt,
            int startsAt,
            String fiscalPeriod,
            GlobalDeferralBatchStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.segment = segment;
        this.updatedAt = updatedAt;
        this.startsAt = startsAt;
        this.fiscalPeriod = fiscalPeriod;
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

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public GlobalDeferralBatchStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDeferralBatchStatus status) {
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

    public boolean canMoveTo(GlobalDeferralBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == GlobalDeferralBatchStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == GlobalDeferralBatchStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalDeferralBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global deferral batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) updatedAt - (double) startsAt) * 100.0) / 100.0;
    }

    public GlobalDeferralBatch copy() {
        return new GlobalDeferralBatch(
                code,
                label,
                visible,
                contactEmail,
                segment,
                updatedAt,
                startsAt,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
