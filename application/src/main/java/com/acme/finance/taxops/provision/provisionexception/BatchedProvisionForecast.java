package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.text.Text;

/** The record of a batched provision forecast and its current status. */
public final class BatchedProvisionForecast {
    private String code;
    private String label;
    private double margin;
    private final double maximum;
    private int valueDate;
    private final String title;
    private int createdAt;
    private BatchedProvisionForecastStatus status;

    public BatchedProvisionForecast(
            String code,
            String label,
            double margin,
            double maximum,
            int valueDate,
            String title,
            int createdAt,
            BatchedProvisionForecastStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.maximum = maximum;
        this.valueDate = valueDate;
        this.title = title;
        this.createdAt = createdAt;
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

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public BatchedProvisionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedProvisionForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedProvisionForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BatchedProvisionForecastStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedProvisionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched provision forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round((maximum + (double) valueDate) * 100.0) / 100.0;
    }

    public BatchedProvisionForecast copy() {
        return new BatchedProvisionForecast(code, label, margin, maximum, valueDate, title, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
