package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.text.Text;

/** The record of a default attestation claim and its current status. */
public final class DefaultAttestationClaim {
    private final String code;
    private String title;
    private String costCenter;
    private final boolean pinned;
    private final double minimum;
    private int valueDate;
    private DefaultAttestationClaimStatus status;

    public DefaultAttestationClaim(
            String code,
            String title,
            String costCenter,
            boolean pinned,
            double minimum,
            int valueDate,
            DefaultAttestationClaimStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.pinned = pinned;
        this.minimum = minimum;
        this.valueDate = valueDate;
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

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public DefaultAttestationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultAttestationClaimStatus status) {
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

    public boolean canMoveTo(DefaultAttestationClaimStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DefaultAttestationClaimStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == DefaultAttestationClaimStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == DefaultAttestationClaimStatus.REOPENED || next == DefaultAttestationClaimStatus.ARCHIVED;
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

    public void moveTo(DefaultAttestationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default attestation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) valueDate + minimum) * 100.0) / 100.0;
    }

    public DefaultAttestationClaim copy() {
        return new DefaultAttestationClaim(code, title, costCenter, pinned, minimum, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
