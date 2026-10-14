package com.acme.finance.fpna.variance.request;

import com.acme.finance.kit.text.Text;

/** The record of a variance request and its current status. */
public final class VarianceRequest {
    private final String code;
    private final String label;
    private final String timezone;
    private final double ratio;
    private final double weight;
    private final double approvalLimit;
    private final double minimum;
    private final String region;
    private final String category;
    private final String description;
    private VarianceRequestStatus status;

    public VarianceRequest(
            String code,
            String label,
            String timezone,
            double ratio,
            double weight,
            double approvalLimit,
            double minimum,
            String region,
            String category,
            String description,
            VarianceRequestStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.ratio = ratio;
        this.weight = weight;
        this.approvalLimit = approvalLimit;
        this.minimum = minimum;
        this.region = region;
        this.category = category;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getRatio() {
        return ratio;
    }

    public double getWeight() {
        return weight;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getRegion() {
        return region;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public VarianceRequestStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceRequestStatus status) {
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

    public boolean canMoveTo(VarianceRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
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

    public void moveTo(VarianceRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedValue() {
        return Math.round(minimum * weight * 100.0) / 100.0;
    }

    public VarianceRequest copy() {
        return new VarianceRequest(
                code,
                label,
                timezone,
                ratio,
                weight,
                approvalLimit,
                minimum,
                region,
                category,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
