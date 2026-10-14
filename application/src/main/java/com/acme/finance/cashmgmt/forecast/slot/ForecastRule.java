package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One forecast rule, with what the planners need to act on it. */
public final class ForecastRule {
    private String code;
    private String title;
    private final String checksum;
    private double fxRate;
    private String invoiceRef;
    private final List<String> tags;
    private final String counterparty;
    private ForecastRuleStatus status;

    public ForecastRule(
            String code,
            String title,
            String checksum,
            double fxRate,
            String invoiceRef,
            List<String> tags,
            String counterparty,
            ForecastRuleStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.fxRate = fxRate;
        this.invoiceRef = invoiceRef;
        this.tags = tags;
        this.counterparty = counterparty;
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

    public String getChecksum() {
        return checksum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public ForecastRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastRuleStatus status) {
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

    public boolean canMoveTo(ForecastRuleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ForecastRuleStatus.DRAINING;
            }
            case DRAINING -> {
                return next == ForecastRuleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ForecastRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "forecast rule", code);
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
        return fxRate;
    }

    public ForecastRule copy() {
        return new ForecastRule(code, title, checksum, fxRate, invoiceRef, tags, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
