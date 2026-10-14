package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A pending lease override as the lease team keeps it. */
public final class PendingLeaseOverride {
    private String code;
    private String title;
    private String ownerId;
    private final List<String> tags;
    private final double threshold;
    private PendingLeaseOverrideStatus status;

    public PendingLeaseOverride(
            String code,
            String title,
            String ownerId,
            List<String> tags,
            double threshold,
            PendingLeaseOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.tags = tags;
        this.threshold = threshold;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getThreshold() {
        return threshold;
    }

    public PendingLeaseOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLeaseOverrideStatus status) {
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

    public boolean canMoveTo(PendingLeaseOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingLeaseOverrideStatus.APPROVED || next == PendingLeaseOverrideStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == PendingLeaseOverrideStatus.REJECTED || next == PendingLeaseOverrideStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PendingLeaseOverrideStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingLeaseOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending lease override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return threshold;
    }

    public PendingLeaseOverride copy() {
        return new PendingLeaseOverride(code, title, ownerId, tags, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
