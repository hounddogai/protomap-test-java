package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.text.Text;

/** One legacy credit line agreement, with what the planners need to act on it. */
public final class LegacyCreditLineAgreement {
    private final String code;
    private final String title;
    private final double discount;
    private final String reviewer;
    private final String phone;
    private final boolean visible;
    private final double ratio;
    private final String entityCode;
    private final int capacity;
    private LegacyCreditLineAgreementStatus status;

    public LegacyCreditLineAgreement(
            String code,
            String title,
            double discount,
            String reviewer,
            String phone,
            boolean visible,
            double ratio,
            String entityCode,
            int capacity,
            LegacyCreditLineAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.reviewer = reviewer;
        this.phone = phone;
        this.visible = visible;
        this.ratio = ratio;
        this.entityCode = entityCode;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getRatio() {
        return ratio;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public LegacyCreditLineAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCreditLineAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyCreditLineAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyCreditLineAgreementStatus.REVOKED;
            }
            case GRANTED -> {
                return next == LegacyCreditLineAgreementStatus.REVOKED || next == LegacyCreditLineAgreementStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LegacyCreditLineAgreementStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCreditLineAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy credit line agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((discount + (double) capacity) * 100.0) / 100.0;
    }

    public LegacyCreditLineAgreement copy() {
        return new LegacyCreditLineAgreement(
                code,
                title,
                discount,
                reviewer,
                phone,
                visible,
                ratio,
                entityCode,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
