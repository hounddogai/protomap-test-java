package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;

/** One batched tax lot metric, with what the planners need to act on it. */
public final class BatchedTaxLotMetric {
    private String code;
    private String label;
    private final int sequence;
    private final boolean archived;
    private final String phone;
    private double exposure;
    private final String currency;
    private final String contactEmail;
    private final String country;
    private final int durationMinutes;
    private BatchedTaxLotMetricStatus status;

    public BatchedTaxLotMetric(
            String code,
            String label,
            int sequence,
            boolean archived,
            String phone,
            double exposure,
            String currency,
            String contactEmail,
            String country,
            int durationMinutes,
            BatchedTaxLotMetricStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.archived = archived;
        this.phone = phone;
        this.exposure = exposure;
        this.currency = currency;
        this.contactEmail = contactEmail;
        this.country = country;
        this.durationMinutes = durationMinutes;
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

    public int getSequence() {
        return sequence;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getPhone() {
        return phone;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getCurrency() {
        return currency;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCountry() {
        return country;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public BatchedTaxLotMetricStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedTaxLotMetricStatus status) {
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

    public boolean canMoveTo(BatchedTaxLotMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedTaxLotMetricStatus.IN_PROGRESS || next == BatchedTaxLotMetricStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedTaxLotMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched tax lot metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedValue() {
        return Math.round((exposure - (double) durationMinutes) * 100.0) / 100.0;
    }

    public BatchedTaxLotMetric copy() {
        return new BatchedTaxLotMetric(
                code,
                label,
                sequence,
                archived,
                phone,
                exposure,
                currency,
                contactEmail,
                country,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
