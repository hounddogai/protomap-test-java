package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.text.Text;

/** One manual liquidity metric, with what the planners need to act on it. */
public final class ManualLiquidityMetric {
    private String code;
    private String name;
    private final int retries;
    private final int batchSize;
    private String costCenter;
    private final String contactEmail;
    private final String locale;
    private double amount;
    private final String country;
    private ManualLiquidityMetricStatus status;

    public ManualLiquidityMetric(
            String code,
            String name,
            int retries,
            int batchSize,
            String costCenter,
            String contactEmail,
            String locale,
            double amount,
            String country,
            ManualLiquidityMetricStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.batchSize = batchSize;
        this.costCenter = costCenter;
        this.contactEmail = contactEmail;
        this.locale = locale;
        this.amount = amount;
        this.country = country;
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

    public int getRetries() {
        return retries;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getLocale() {
        return locale;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCountry() {
        return country;
    }

    public ManualLiquidityMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLiquidityMetricStatus status) {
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

    public boolean canMoveTo(ManualLiquidityMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ManualLiquidityMetricStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ManualLiquidityMetricStatus.COMPLETED;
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

    public void moveTo(ManualLiquidityMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual liquidity metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) retries - (double) batchSize) * 100.0) / 100.0;
    }

    public ManualLiquidityMetric copy() {
        return new ManualLiquidityMetric(
                code,
                name,
                retries,
                batchSize,
                costCenter,
                contactEmail,
                locale,
                amount,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
