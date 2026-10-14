package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A bank statement metric. Its code is unique within a tenant. */
public final class BankStatementMetric {
    private final String code;
    private final String name;
    private final double ratio;
    private final List<String> tags;
    private final int valueDate;
    private final double rate;
    private final double minimum;
    private int version;
    private final int tenorDays;
    private final boolean visible;
    private BankStatementMetricStatus status;

    public BankStatementMetric(
            String code,
            String name,
            double ratio,
            List<String> tags,
            int valueDate,
            double rate,
            double minimum,
            int version,
            int tenorDays,
            boolean visible,
            BankStatementMetricStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.tags = tags;
        this.valueDate = valueDate;
        this.rate = rate;
        this.minimum = minimum;
        this.version = version;
        this.tenorDays = tenorDays;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRatio() {
        return ratio;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getRate() {
        return rate;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isVisible() {
        return visible;
    }

    public BankStatementMetricStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementMetricStatus status) {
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

    public boolean canMoveTo(BankStatementMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BankStatementMetricStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == BankStatementMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netValue() {
        return Math.round((double) valueDate * (double) version * 100.0) / 100.0;
    }

    public BankStatementMetric copy() {
        return new BankStatementMetric(
                code,
                name,
                ratio,
                tags,
                valueDate,
                rate,
                minimum,
                version,
                tenorDays,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
