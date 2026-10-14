package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.text.Text;

/** A sweep manifest as the sweep team keeps it. */
public final class SweepManifest {
    private String code;
    private String title;
    private final String checksum;
    private String category;
    private final double approvalLimit;
    private final String ownerId;
    private SweepManifestStatus status;

    public SweepManifest(
            String code,
            String title,
            String checksum,
            String category,
            double approvalLimit,
            String ownerId,
            SweepManifestStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.category = category;
        this.approvalLimit = approvalLimit;
        this.ownerId = ownerId;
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

    public String getChecksum() {
        return checksum;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public SweepManifestStatus getStatus() {
        return status;
    }

    public void setStatus(SweepManifestStatus status) {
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

    public boolean canMoveTo(SweepManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SweepManifestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SweepManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "sweep manifest", code);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public SweepManifest copy() {
        return new SweepManifest(code, title, checksum, category, approvalLimit, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
