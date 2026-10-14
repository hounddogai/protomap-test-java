package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;

/** A distribution entry. Its code is unique within a tenant. */
public final class DistributionEntry {
    private String code;
    private String title;
    private final String costCenter;
    private int attempts;
    private final int windowDays;
    private String notes;
    private final int retries;
    private final boolean approved;
    private final String label;
    private DistributionEntryStatus status;

    public DistributionEntry(
            String code,
            String title,
            String costCenter,
            int attempts,
            int windowDays,
            String notes,
            int retries,
            boolean approved,
            String label,
            DistributionEntryStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.attempts = attempts;
        this.windowDays = windowDays;
        this.notes = notes;
        this.retries = retries;
        this.approved = approved;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getLabel() {
        return label;
    }

    public DistributionEntryStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionEntryStatus status) {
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

    public boolean canMoveTo(DistributionEntryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "distribution entry", code);
    }

    public double adjustedExposure() {
        return Math.round((double) windowDays * (double) retries * 100.0) / 100.0;
    }

    public DistributionEntry copy() {
        return new DistributionEntry(
                code,
                title,
                costCenter,
                attempts,
                windowDays,
                notes,
                retries,
                approved,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
