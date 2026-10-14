package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.text.Text;

/** One allocation audit, with what the planners need to act on it. */
public final class AllocationAudit {
    private String code;
    private final String title;
    private int retries;
    private final double maximum;
    private final boolean pinned;
    private double weight;
    private final int windowDays;
    private int version;
    private final String label;
    private AllocationAuditStatus status;

    public AllocationAudit(
            String code,
            String title,
            int retries,
            double maximum,
            boolean pinned,
            double weight,
            int windowDays,
            int version,
            String label,
            AllocationAuditStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.maximum = maximum;
        this.pinned = pinned;
        this.weight = weight;
        this.windowDays = windowDays;
        this.version = version;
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

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLabel() {
        return label;
    }

    public AllocationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationAuditStatus status) {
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

    public boolean canMoveTo(AllocationAuditStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AllocationAuditStatus.REVOKED || next == AllocationAuditStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double netLoad() {
        return Math.round((double) retries * weight * 100.0) / 100.0;
    }

    public AllocationAudit copy() {
        return new AllocationAudit(code, title, retries, maximum, pinned, weight, windowDays, version, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
