package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.text.Text;

/** A filing batch as the filing team keeps it. */
public final class FilingBatch {
    private String code;
    private final String label;
    private final boolean approved;
    private String region;
    private final int graceDays;
    private final int attempts;
    private String ownerId;
    private FilingBatchStatus status;

    public FilingBatch(
            String code,
            String label,
            boolean approved,
            String region,
            int graceDays,
            int attempts,
            String ownerId,
            FilingBatchStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.region = region;
        this.graceDays = graceDays;
        this.attempts = attempts;
        this.ownerId = ownerId;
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

    public boolean isApproved() {
        return approved;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public FilingBatchStatus getStatus() {
        return status;
    }

    public void setStatus(FilingBatchStatus status) {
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

    public boolean canMoveTo(FilingBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FilingBatchStatus.GRANTED || next == FilingBatchStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == FilingBatchStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FilingBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round((double) attempts * (double) graceDays * 100.0) / 100.0;
    }

    public FilingBatch copy() {
        return new FilingBatch(code, label, approved, region, graceDays, attempts, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
