package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A approval chain estimate as the approval chain team keeps it. */
public final class ApprovalChainEstimate {
    private final String code;
    private String title;
    private final List<String> tags;
    private final String category;
    private String entityCode;
    private final int limit;
    private final double taxRate;
    private final String name;
    private final String source;
    private final int valueDate;
    private double cost;
    private ApprovalChainEstimateStatus status;

    public ApprovalChainEstimate(
            String code,
            String title,
            List<String> tags,
            String category,
            String entityCode,
            int limit,
            double taxRate,
            String name,
            String source,
            int valueDate,
            double cost,
            ApprovalChainEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.category = category;
        this.entityCode = entityCode;
        this.limit = limit;
        this.taxRate = taxRate;
        this.name = name;
        this.source = source;
        this.valueDate = valueDate;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCategory() {
        return category;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getLimit() {
        return limit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public ApprovalChainEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainEstimateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ApprovalChainEstimateStatus.VALIDATED || next == ApprovalChainEstimateStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "approval chain estimate", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedVolume() {
        return Math.round(((double) limit - cost) * 100.0) / 100.0;
    }

    public ApprovalChainEstimate copy() {
        return new ApprovalChainEstimate(
                code,
                title,
                tags,
                category,
                entityCode,
                limit,
                taxRate,
                name,
                source,
                valueDate,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
