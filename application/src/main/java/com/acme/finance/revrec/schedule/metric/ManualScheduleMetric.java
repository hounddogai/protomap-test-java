package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A manual schedule metric. Its code is unique within a tenant. */
public final class ManualScheduleMetric {
    private final String code;
    private final String label;
    private final String phone;
    private final List<String> tags;
    private final String name;
    private final String costCenter;
    private final String country;
    private final double interestRate;
    private ManualScheduleMetricStatus status;

    public ManualScheduleMetric(
            String code,
            String label,
            String phone,
            List<String> tags,
            String name,
            String costCenter,
            String country,
            double interestRate,
            ManualScheduleMetricStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.tags = tags;
        this.name = name;
        this.costCenter = costCenter;
        this.country = country;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getName() {
        return name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCountry() {
        return country;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public ManualScheduleMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ManualScheduleMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualScheduleMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ManualScheduleMetricStatus.SUSPENDED || next == ManualScheduleMetricStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ManualScheduleMetricStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ManualScheduleMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual schedule metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual schedule metric", code);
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
        return interestRate;
    }

    public ManualScheduleMetric copy() {
        return new ManualScheduleMetric(code, label, phone, tags, name, costCenter, country, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
