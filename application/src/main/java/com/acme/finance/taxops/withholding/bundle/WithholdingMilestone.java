package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A withholding milestone. Its code is unique within a tenant. */
public final class WithholdingMilestone {
    private final String code;
    private final String title;
    private final String costCenter;
    private final String category;
    private final List<String> tags;
    private final String label;
    private final String phone;
    private final String entityCode;
    private final double cost;
    private WithholdingMilestoneStatus status;

    public WithholdingMilestone(
            String code,
            String title,
            String costCenter,
            String category,
            List<String> tags,
            String label,
            String phone,
            String entityCode,
            double cost,
            WithholdingMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.category = category;
        this.tags = tags;
        this.label = label;
        this.phone = phone;
        this.entityCode = entityCode;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCategory() {
        return category;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCost() {
        return cost;
    }

    public WithholdingMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingMilestoneStatus status) {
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

    public boolean canMoveTo(WithholdingMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WithholdingMilestoneStatus.APPROVED;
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

    public void moveTo(WithholdingMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "withholding milestone", code);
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
        return cost;
    }

    public WithholdingMilestone copy() {
        return new WithholdingMilestone(
                code,
                title,
                costCenter,
                category,
                tags,
                label,
                phone,
                entityCode,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
