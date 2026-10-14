package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.text.Text;

/** One adaptive commitment ledger, with what the planners need to act on it. */
public final class AdaptiveCommitmentLedger {
    private String code;
    private String label;
    private int tenorDays;
    private String notes;
    private final String channel;
    private final double exposure;
    private final boolean visible;
    private final String fiscalPeriod;
    private final String phone;
    private final boolean active;
    private AdaptiveCommitmentLedgerStatus status;

    public AdaptiveCommitmentLedger(
            String code,
            String label,
            int tenorDays,
            String notes,
            String channel,
            double exposure,
            boolean visible,
            String fiscalPeriod,
            String phone,
            boolean active,
            AdaptiveCommitmentLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.notes = notes;
        this.channel = channel;
        this.exposure = exposure;
        this.visible = visible;
        this.fiscalPeriod = fiscalPeriod;
        this.phone = phone;
        this.active = active;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getChannel() {
        return channel;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public AdaptiveCommitmentLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCommitmentLedgerStatus status) {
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

    public boolean canMoveTo(AdaptiveCommitmentLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AdaptiveCommitmentLedgerStatus.REJECTED;
            }
            case APPROVED -> {
                return next == AdaptiveCommitmentLedgerStatus.REJECTED || next == AdaptiveCommitmentLedgerStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AdaptiveCommitmentLedgerStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveCommitmentLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive commitment ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedValue() {
        return Math.round(((double) tenorDays + exposure) * 100.0) / 100.0;
    }

    public AdaptiveCommitmentLedger copy() {
        return new AdaptiveCommitmentLedger(
                code,
                label,
                tenorDays,
                notes,
                channel,
                exposure,
                visible,
                fiscalPeriod,
                phone,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
