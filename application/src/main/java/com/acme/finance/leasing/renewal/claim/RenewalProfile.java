package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One renewal profile, with what the planners need to act on it. */
public final class RenewalProfile {
    private String code;
    private String title;
    private String costCenter;
    private final List<String> tags;
    private double budget;
    private double fxRate;
    private double discount;
    private RenewalProfileStatus status;

    public RenewalProfile(
            String code,
            String title,
            String costCenter,
            List<String> tags,
            double budget,
            double fxRate,
            double discount,
            RenewalProfileStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.tags = tags;
        this.budget = budget;
        this.fxRate = fxRate;
        this.discount = discount;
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

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public RenewalProfileStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RenewalProfileStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RenewalProfileStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RenewalProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal profile %s cannot move from %s to %s", code, status, next));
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

    public double netExposure() {
        return Math.round(fxRate * budget * 100.0) / 100.0;
    }

    public RenewalProfile copy() {
        return new RenewalProfile(code, title, costCenter, tags, budget, fxRate, discount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
