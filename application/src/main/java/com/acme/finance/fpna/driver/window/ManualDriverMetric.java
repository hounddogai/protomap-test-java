package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.text.Text;

/** One manual driver metric, with what the planners need to act on it. */
public final class ManualDriverMetric {
    private final String code;
    private String label;
    private String category;
    private final String summary;
    private final double interestRate;
    private final double discount;
    private double exposure;
    private final int quantity;
    private final int priority;
    private final String contactEmail;
    private ManualDriverMetricStatus status;

    public ManualDriverMetric(
            String code,
            String label,
            String category,
            String summary,
            double interestRate,
            double discount,
            double exposure,
            int quantity,
            int priority,
            String contactEmail,
            ManualDriverMetricStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.summary = summary;
        this.interestRate = interestRate;
        this.discount = discount;
        this.exposure = exposure;
        this.quantity = quantity;
        this.priority = priority;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSummary() {
        return summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getDiscount() {
        return discount;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPriority() {
        return priority;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public ManualDriverMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ManualDriverMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualDriverMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ManualDriverMetricStatus.SCHEDULED || next == ManualDriverMetricStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ManualDriverMetricStatus.IN_PROGRESS || next == ManualDriverMetricStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ManualDriverMetricStatus.COMPLETED || next == ManualDriverMetricStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualDriverMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual driver metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual driver metric", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) quantity - (double) priority) * 100.0) / 100.0;
    }

    public ManualDriverMetric copy() {
        return new ManualDriverMetric(
                code,
                label,
                category,
                summary,
                interestRate,
                discount,
                exposure,
                quantity,
                priority,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
