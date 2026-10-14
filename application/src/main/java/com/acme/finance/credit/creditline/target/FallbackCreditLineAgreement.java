package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;

/** A fallback credit line agreement as the credit line team keeps it. */
public final class FallbackCreditLineAgreement {
    private final String code;
    private final String title;
    private final String locale;
    private final String entityCode;
    private final double floorValue;
    private final int sequence;
    private FallbackCreditLineAgreementStatus status;

    public FallbackCreditLineAgreement(
            String code,
            String title,
            String locale,
            String entityCode,
            double floorValue,
            int sequence,
            FallbackCreditLineAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.entityCode = entityCode;
        this.floorValue = floorValue;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getSequence() {
        return sequence;
    }

    public FallbackCreditLineAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCreditLineAgreementStatus status) {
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

    public boolean canMoveTo(FallbackCreditLineAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == FallbackCreditLineAgreementStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == FallbackCreditLineAgreementStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackCreditLineAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback credit line agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) sequence - floorValue) * 100.0) / 100.0;
    }

    public FallbackCreditLineAgreement copy() {
        return new FallbackCreditLineAgreement(code, title, locale, entityCode, floorValue, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
