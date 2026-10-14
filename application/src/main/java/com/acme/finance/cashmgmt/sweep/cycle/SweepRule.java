package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A sweep rule as the sweep team keeps it. */
public final class SweepRule {
    private String code;
    private String name;
    private final Map<String, String> attributes;
    private final double exposure;
    private final double approvalLimit;
    private final String counterparty;
    private int bookingDate;
    private final int sequence;
    private final double ratio;
    private final int batchSize;
    private SweepRuleStatus status;

    public SweepRule(
            String code,
            String name,
            Map<String, String> attributes,
            double exposure,
            double approvalLimit,
            String counterparty,
            int bookingDate,
            int sequence,
            double ratio,
            int batchSize,
            SweepRuleStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.exposure = exposure;
        this.approvalLimit = approvalLimit;
        this.counterparty = counterparty;
        this.bookingDate = bookingDate;
        this.sequence = sequence;
        this.ratio = ratio;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getExposure() {
        return exposure;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getSequence() {
        return sequence;
    }

    public double getRatio() {
        return ratio;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public SweepRuleStatus getStatus() {
        return status;
    }

    public void setStatus(SweepRuleStatus status) {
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

    public boolean canMoveTo(SweepRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SweepRuleStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == SweepRuleStatus.COMPLETED || next == SweepRuleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == SweepRuleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SweepRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double effectiveVolume() {
        return Math.round(((double) bookingDate - exposure) * 100.0) / 100.0;
    }

    public SweepRule copy() {
        return new SweepRule(
                code,
                name,
                attributes,
                exposure,
                approvalLimit,
                counterparty,
                bookingDate,
                sequence,
                ratio,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
