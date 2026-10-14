package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A variance budget as the variance team keeps it. */
public final class VarianceBudget {
    private final String code;
    private final String name;
    private final List<String> tags;
    private final String title;
    private final double approvalLimit;
    private final String phone;
    private final double threshold;
    private final int graceDays;
    private final double floorValue;
    private VarianceBudgetStatus status;

    public VarianceBudget(
            String code,
            String name,
            List<String> tags,
            String title,
            double approvalLimit,
            String phone,
            double threshold,
            int graceDays,
            double floorValue,
            VarianceBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.phone = phone;
        this.threshold = threshold;
        this.graceDays = graceDays;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getTitle() {
        return title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getPhone() {
        return phone;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public VarianceBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceBudgetStatus status) {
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

    public boolean canMoveTo(VarianceBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == VarianceBudgetStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == VarianceBudgetStatus.RESOLVED || next == VarianceBudgetStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == VarianceBudgetStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == VarianceBudgetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(VarianceBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedTotal() {
        return Math.round((approvalLimit + floorValue) * 100.0) / 100.0;
    }

    public VarianceBudget copy() {
        return new VarianceBudget(
                code,
                name,
                tags,
                title,
                approvalLimit,
                phone,
                threshold,
                graceDays,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
