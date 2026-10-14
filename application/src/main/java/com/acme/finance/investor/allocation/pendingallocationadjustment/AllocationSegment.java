package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A allocation segment. Its code is unique within a tenant. */
public final class AllocationSegment {
    private final String code;
    private final String title;
    private final String ownerId;
    private final String unit;
    private final double amount;
    private final boolean approved;
    private final double weight;
    private final String reviewer;
    private final String summary;
    private final List<String> tags;
    private final String externalRef;
    private AllocationSegmentStatus status;

    public AllocationSegment(
            String code,
            String title,
            String ownerId,
            String unit,
            double amount,
            boolean approved,
            double weight,
            String reviewer,
            String summary,
            List<String> tags,
            String externalRef,
            AllocationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.unit = unit;
        this.amount = amount;
        this.approved = approved;
        this.weight = weight;
        this.reviewer = reviewer;
        this.summary = summary;
        this.tags = tags;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getUnit() {
        return unit;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getWeight() {
        return weight;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSummary() {
        return summary;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public AllocationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationSegmentStatus status) {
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

    public boolean canMoveTo(AllocationSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netValue() {
        return Math.round((weight + amount) * 100.0) / 100.0;
    }

    public AllocationSegment copy() {
        return new AllocationSegment(
                code,
                title,
                ownerId,
                unit,
                amount,
                approved,
                weight,
                reviewer,
                summary,
                tags,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
