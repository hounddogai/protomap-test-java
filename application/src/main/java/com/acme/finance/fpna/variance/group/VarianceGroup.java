package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.text.Text;

/** One variance group, with what the planners need to act on it. */
public final class VarianceGroup {
    private String code;
    private String title;
    private double budget;
    private double discount;
    private double ratio;
    private VarianceGroupStatus status;

    public VarianceGroup(
            String code,
            String title,
            double budget,
            double discount,
            double ratio,
            VarianceGroupStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.discount = discount;
        this.ratio = ratio;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public VarianceGroupStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceGroupStatus status) {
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

    public boolean canMoveTo(VarianceGroupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == VarianceGroupStatus.PUBLISHED || next == VarianceGroupStatus.RETIRED;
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

    public void moveTo(VarianceGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round((discount - budget) * 100.0) / 100.0;
    }

    public VarianceGroup copy() {
        return new VarianceGroup(code, title, budget, discount, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
