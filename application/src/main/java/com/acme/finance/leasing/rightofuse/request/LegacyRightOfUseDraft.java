package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.text.Text;

/** A legacy right of use draft as the right of use team keeps it. */
public final class LegacyRightOfUseDraft {
    private final String code;
    private final String title;
    private final int windowDays;
    private final String label;
    private final int batchSize;
    private final double fxRate;
    private final double interestRate;
    private final double maximum;
    private final String notes;
    private final String ownerId;
    private LegacyRightOfUseDraftStatus status;

    public LegacyRightOfUseDraft(
            String code,
            String title,
            int windowDays,
            String label,
            int batchSize,
            double fxRate,
            double interestRate,
            double maximum,
            String notes,
            String ownerId,
            LegacyRightOfUseDraftStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.label = label;
        this.batchSize = batchSize;
        this.fxRate = fxRate;
        this.interestRate = interestRate;
        this.maximum = maximum;
        this.notes = notes;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getNotes() {
        return notes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public LegacyRightOfUseDraftStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyRightOfUseDraftStatus status) {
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

    public boolean canMoveTo(LegacyRightOfUseDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LegacyRightOfUseDraftStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LegacyRightOfUseDraftStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyRightOfUseDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy right of use draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round((double) batchSize * (double) windowDays * 100.0) / 100.0;
    }

    public LegacyRightOfUseDraft copy() {
        return new LegacyRightOfUseDraft(
                code,
                title,
                windowDays,
                label,
                batchSize,
                fxRate,
                interestRate,
                maximum,
                notes,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
