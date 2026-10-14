package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One tiered accrual segment, with what the planners need to act on it. */
public final class TieredAccrualSegment {
    private final String code;
    private final String title;
    private final int quantity;
    private final String category;
    private final String region;
    private final List<String> tags;
    private final String costCenter;
    private final double weight;
    private TieredAccrualSegmentStatus status;

    public TieredAccrualSegment(
            String code,
            String title,
            int quantity,
            String category,
            String region,
            List<String> tags,
            String costCenter,
            double weight,
            TieredAccrualSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.category = category;
        this.region = region;
        this.tags = tags;
        this.costCenter = costCenter;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public String getRegion() {
        return region;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getWeight() {
        return weight;
    }

    public TieredAccrualSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAccrualSegmentStatus status) {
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

    public boolean canMoveTo(TieredAccrualSegmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredAccrualSegmentStatus.QUEUED || next == TieredAccrualSegmentStatus.RUNNING;
            }
            case QUEUED -> {
                return next == TieredAccrualSegmentStatus.DONE;
            }
            case RUNNING -> {
                return next == TieredAccrualSegmentStatus.DONE;
            }
            case DONE -> {
                return next == TieredAccrualSegmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredAccrualSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered accrual segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered accrual segment", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round((weight + (double) quantity) * 100.0) / 100.0;
    }

    public TieredAccrualSegment copy() {
        return new TieredAccrualSegment(code, title, quantity, category, region, tags, costCenter, weight, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
