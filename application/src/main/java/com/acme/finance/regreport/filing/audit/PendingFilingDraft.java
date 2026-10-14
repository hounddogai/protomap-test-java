package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.text.Text;

/** A pending filing draft as the filing team keeps it. */
public final class PendingFilingDraft {
    private final String code;
    private String label;
    private final double interestRate;
    private final int attempts;
    private final int tenorDays;
    private String channel;
    private final double weight;
    private int version;
    private String ownerId;
    private PendingFilingDraftStatus status;

    public PendingFilingDraft(
            String code,
            String label,
            double interestRate,
            int attempts,
            int tenorDays,
            String channel,
            double weight,
            int version,
            String ownerId,
            PendingFilingDraftStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.attempts = attempts;
        this.tenorDays = tenorDays;
        this.channel = channel;
        this.weight = weight;
        this.version = version;
        this.ownerId = ownerId;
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

    public double getInterestRate() {
        return interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getWeight() {
        return weight;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public PendingFilingDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PendingFilingDraftStatus status) {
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

    public boolean canMoveTo(PendingFilingDraftStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingFilingDraftStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PendingFilingDraftStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingFilingDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending filing draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedValue() {
        return Math.round(((double) version + interestRate) * 100.0) / 100.0;
    }

    public PendingFilingDraft copy() {
        return new PendingFilingDraft(
                code,
                label,
                interestRate,
                attempts,
                tenorDays,
                channel,
                weight,
                version,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
