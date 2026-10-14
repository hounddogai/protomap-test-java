package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A primary rating plan. Its code is unique within a tenant. */
public final class PrimaryRatingPlan {
    private String code;
    private String label;
    private int version;
    private double cost;
    private double interestRate;
    private final String glAccount;
    private final List<String> tags;
    private final String timezone;
    private final String category;
    private final String region;
    private PrimaryRatingPlanStatus status;

    public PrimaryRatingPlan(
            String code,
            String label,
            int version,
            double cost,
            double interestRate,
            String glAccount,
            List<String> tags,
            String timezone,
            String category,
            String region,
            PrimaryRatingPlanStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.cost = cost;
        this.interestRate = interestRate;
        this.glAccount = glAccount;
        this.tags = tags;
        this.timezone = timezone;
        this.category = category;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public String getRegion() {
        return region;
    }

    public PrimaryRatingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryRatingPlanStatus status) {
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

    public boolean canMoveTo(PrimaryRatingPlanStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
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
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryRatingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary rating plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary rating plan", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedValue() {
        return Math.round((double) version * interestRate * 100.0) / 100.0;
    }

    public PrimaryRatingPlan copy() {
        return new PrimaryRatingPlan(
                code,
                label,
                version,
                cost,
                interestRate,
                glAccount,
                tags,
                timezone,
                category,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
