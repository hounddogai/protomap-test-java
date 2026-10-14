package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.text.Text;

/** One pending nexus entry, with what the planners need to act on it. */
public final class PendingNexusEntry {
    private final String code;
    private final String title;
    private final String notes;
    private final String summary;
    private final int retries;
    private final String checksum;
    private final boolean visible;
    private final double taxRate;
    private final double principal;
    private final double ratio;
    private final double cost;
    private PendingNexusEntryStatus status;

    public PendingNexusEntry(
            String code,
            String title,
            String notes,
            String summary,
            int retries,
            String checksum,
            boolean visible,
            double taxRate,
            double principal,
            double ratio,
            double cost,
            PendingNexusEntryStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.summary = summary;
        this.retries = retries;
        this.checksum = checksum;
        this.visible = visible;
        this.taxRate = taxRate;
        this.principal = principal;
        this.ratio = ratio;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public String getSummary() {
        return summary;
    }

    public int getRetries() {
        return retries;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCost() {
        return cost;
    }

    public PendingNexusEntryStatus getStatus() {
        return status;
    }

    public void setStatus(PendingNexusEntryStatus status) {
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

    public boolean canMoveTo(PendingNexusEntryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PendingNexusEntryStatus.REOPENED || next == PendingNexusEntryStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PendingNexusEntryStatus.RESOLVED || next == PendingNexusEntryStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PendingNexusEntryStatus.REOPENED || next == PendingNexusEntryStatus.ARCHIVED;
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

    public void moveTo(PendingNexusEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending nexus entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((ratio - cost) * 100.0) / 100.0;
    }

    public PendingNexusEntry copy() {
        return new PendingNexusEntry(
                code,
                title,
                notes,
                summary,
                retries,
                checksum,
                visible,
                taxRate,
                principal,
                ratio,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
