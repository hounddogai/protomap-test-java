package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.text.Text;

/** A legacy attestation preference. Its code is unique within a tenant. */
public final class LegacyAttestationPreference {
    private final String code;
    private String label;
    private String ownerId;
    private String costCenter;
    private final int tenorDays;
    private final String reviewer;
    private final String counterparty;
    private LegacyAttestationPreferenceStatus status;

    public LegacyAttestationPreference(
            String code,
            String label,
            String ownerId,
            String costCenter,
            int tenorDays,
            String reviewer,
            String counterparty,
            LegacyAttestationPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.costCenter = costCenter;
        this.tenorDays = tenorDays;
        this.reviewer = reviewer;
        this.counterparty = counterparty;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public LegacyAttestationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAttestationPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAttestationPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LegacyAttestationPreferenceStatus.DONE || next == LegacyAttestationPreferenceStatus.FAILED;
            }
            case DONE -> {
                return next == LegacyAttestationPreferenceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAttestationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy attestation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy attestation preference", code);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public LegacyAttestationPreference copy() {
        return new LegacyAttestationPreference(
                code,
                label,
                ownerId,
                costCenter,
                tenorDays,
                reviewer,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
