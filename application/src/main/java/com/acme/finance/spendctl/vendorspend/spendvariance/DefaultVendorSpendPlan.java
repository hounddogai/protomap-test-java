package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A default vendor spend plan. Its code is unique within a tenant. */
public final class DefaultVendorSpendPlan {
    private String code;
    private String title;
    private String label;
    private double cost;
    private final List<String> tags;
    private DefaultVendorSpendPlanStatus status;

    public DefaultVendorSpendPlan(
            String code,
            String title,
            String label,
            double cost,
            List<String> tags,
            DefaultVendorSpendPlanStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.cost = cost;
        this.tags = tags;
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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public List<String> getTags() {
        return tags;
    }

    public DefaultVendorSpendPlanStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultVendorSpendPlanStatus status) {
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

    public boolean canMoveTo(DefaultVendorSpendPlanStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultVendorSpendPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default vendor spend plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "default vendor spend plan", code);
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

    public DefaultVendorSpendPlan copy() {
        return new DefaultVendorSpendPlan(code, title, label, cost, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
