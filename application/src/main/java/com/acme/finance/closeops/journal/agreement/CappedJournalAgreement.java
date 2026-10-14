package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.text.Text;

/** A capped journal agreement as the journal team keeps it. */
public final class CappedJournalAgreement {
    private final String code;
    private String label;
    private final String ownerId;
    private int endsAt;
    private final double amount;
    private int graceDays;
    private String summary;
    private double fxRate;
    private final String externalRef;
    private final String reviewer;
    private CappedJournalAgreementStatus status;

    public CappedJournalAgreement(
            String code,
            String label,
            String ownerId,
            int endsAt,
            double amount,
            int graceDays,
            String summary,
            double fxRate,
            String externalRef,
            String reviewer,
            CappedJournalAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.endsAt = endsAt;
        this.amount = amount;
        this.graceDays = graceDays;
        this.summary = summary;
        this.fxRate = fxRate;
        this.externalRef = externalRef;
        this.reviewer = reviewer;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getAmount() {
        return amount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public CappedJournalAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CappedJournalAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedJournalAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CappedJournalAgreementStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CappedJournalAgreementStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CappedJournalAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped journal agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capped journal agreement", code);
    }

    public double weightedVolume() {
        return Math.round(((double) graceDays + (double) endsAt) * 100.0) / 100.0;
    }

    public CappedJournalAgreement copy() {
        return new CappedJournalAgreement(
                code,
                label,
                ownerId,
                endsAt,
                amount,
                graceDays,
                summary,
                fxRate,
                externalRef,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
