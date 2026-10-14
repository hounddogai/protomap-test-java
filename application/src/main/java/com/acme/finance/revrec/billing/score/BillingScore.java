package com.acme.finance.revrec.billing.score;

import com.acme.finance.kit.text.Text;

/** A billing score. Its code is unique within a tenant. */
public final class BillingScore {
    private String code;
    private String label;
    private int endsAt;
    private double maximum;
    private final String ledgerCode;
    private String contactEmail;
    private BillingScoreStatus status;

    public BillingScore(
            String code,
            String label,
            int endsAt,
            double maximum,
            String ledgerCode,
            String contactEmail,
            BillingScoreStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.maximum = maximum;
        this.ledgerCode = ledgerCode;
        this.contactEmail = contactEmail;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public BillingScoreStatus getStatus() {
        return status;
    }

    public void setStatus(BillingScoreStatus status) {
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

    public boolean canMoveTo(BillingScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BillingScoreStatus.GRANTED || next == BillingScoreStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BillingScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "billing score", code);
    }

    public double netLoad() {
        return Math.round((maximum + (double) endsAt) * 100.0) / 100.0;
    }

    public BillingScore copy() {
        return new BillingScore(code, label, endsAt, maximum, ledgerCode, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
