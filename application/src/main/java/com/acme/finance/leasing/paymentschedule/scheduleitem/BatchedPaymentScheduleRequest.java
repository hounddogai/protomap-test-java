package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A batched payment schedule request as the payment schedule team keeps it. */
public final class BatchedPaymentScheduleRequest {
    private final String code;
    private final String label;
    private final String checksum;
    private final String country;
    private final int tenorDays;
    private int startsAt;
    private final Map<String, String> attributes;
    private final String title;
    private final int capacity;
    private final String entityCode;
    private final double ceiling;
    private BatchedPaymentScheduleRequestStatus status;

    public BatchedPaymentScheduleRequest(
            String code,
            String label,
            String checksum,
            String country,
            int tenorDays,
            int startsAt,
            Map<String, String> attributes,
            String title,
            int capacity,
            String entityCode,
            double ceiling,
            BatchedPaymentScheduleRequestStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.country = country;
        this.tenorDays = tenorDays;
        this.startsAt = startsAt;
        this.attributes = attributes;
        this.title = title;
        this.capacity = capacity;
        this.entityCode = entityCode;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCountry() {
        return country;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCeiling() {
        return ceiling;
    }

    public BatchedPaymentScheduleRequestStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPaymentScheduleRequestStatus status) {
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

    public boolean canMoveTo(BatchedPaymentScheduleRequestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BatchedPaymentScheduleRequestStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == BatchedPaymentScheduleRequestStatus.REVOKED || next == BatchedPaymentScheduleRequestStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == BatchedPaymentScheduleRequestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedPaymentScheduleRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched payment schedule request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netVolume() {
        return Math.round(((double) capacity - ceiling) * 100.0) / 100.0;
    }

    public BatchedPaymentScheduleRequest copy() {
        return new BatchedPaymentScheduleRequest(
                code,
                label,
                checksum,
                country,
                tenorDays,
                startsAt,
                attributes,
                title,
                capacity,
                entityCode,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
