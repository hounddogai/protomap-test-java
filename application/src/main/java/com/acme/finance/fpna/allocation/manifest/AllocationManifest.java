package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;

/** A allocation manifest as the allocation team keeps it. */
public final class AllocationManifest {
    private String code;
    private final String name;
    private String reviewer;
    private double amount;
    private int revision;
    private String summary;
    private AllocationManifestStatus status;

    public AllocationManifest(
            String code,
            String name,
            String reviewer,
            double amount,
            int revision,
            String summary,
            AllocationManifestStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.amount = amount;
        this.revision = revision;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public AllocationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AllocationManifestStatus.SCHEDULED || next == AllocationManifestStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == AllocationManifestStatus.IN_PROGRESS || next == AllocationManifestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AllocationManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AllocationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) revision - amount) * 100.0) / 100.0;
    }

    public AllocationManifest copy() {
        return new AllocationManifest(code, name, reviewer, amount, revision, summary, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
