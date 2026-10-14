package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.text.Text;

/** A amortization profile as the amortization team keeps it. */
public final class AmortizationProfile {
    private final String code;
    private final String label;
    private final double fxRate;
    private final String channel;
    private final int retries;
    private final String source;
    private final int quantity;
    private final double taxRate;
    private final int graceDays;
    private final String locale;
    private AmortizationProfileStatus status;

    public AmortizationProfile(
            String code,
            String label,
            double fxRate,
            String channel,
            int retries,
            String source,
            int quantity,
            double taxRate,
            int graceDays,
            String locale,
            AmortizationProfileStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.channel = channel;
        this.retries = retries;
        this.source = source;
        this.quantity = quantity;
        this.taxRate = taxRate;
        this.graceDays = graceDays;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getChannel() {
        return channel;
    }

    public int getRetries() {
        return retries;
    }

    public String getSource() {
        return source;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getLocale() {
        return locale;
    }

    public AmortizationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationProfileStatus next) {
        switch (status) {
            case NEW -> {
                return next == AmortizationProfileStatus.RUNNING || next == AmortizationProfileStatus.FAILED;
            }
            case QUEUED -> {
                return next == AmortizationProfileStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round(fxRate * (double) graceDays * 100.0) / 100.0;
    }

    public AmortizationProfile copy() {
        return new AmortizationProfile(
                code,
                label,
                fxRate,
                channel,
                retries,
                source,
                quantity,
                taxRate,
                graceDays,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
