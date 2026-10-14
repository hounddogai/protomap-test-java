package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.text.Text;

/** A capped driver agreement. Its code is unique within a tenant. */
public final class CappedDriverAgreement {
    private final String code;
    private String title;
    private final double minimum;
    private String summary;
    private int updatedAt;
    private String externalRef;
    private final String currency;
    private final double amount;
    private final int tenorDays;
    private final String segment;
    private final String costCenter;
    private CappedDriverAgreementStatus status;

    public CappedDriverAgreement(
            String code,
            String title,
            double minimum,
            String summary,
            int updatedAt,
            String externalRef,
            String currency,
            double amount,
            int tenorDays,
            String segment,
            String costCenter,
            CappedDriverAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.summary = summary;
        this.updatedAt = updatedAt;
        this.externalRef = externalRef;
        this.currency = currency;
        this.amount = amount;
        this.tenorDays = tenorDays;
        this.segment = segment;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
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

    public String getCurrency() {
        return currency;
    }

    public double getAmount() {
        return amount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSegment() {
        return segment;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public CappedDriverAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDriverAgreementStatus status) {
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

    public boolean canMoveTo(CappedDriverAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CappedDriverAgreementStatus.REVOKED || next == CappedDriverAgreementStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedDriverAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped driver agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netValue() {
        return Math.round(minimum * amount * 100.0) / 100.0;
    }

    public CappedDriverAgreement copy() {
        return new CappedDriverAgreement(
                code,
                title,
                minimum,
                summary,
                updatedAt,
                externalRef,
                currency,
                amount,
                tenorDays,
                segment,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
