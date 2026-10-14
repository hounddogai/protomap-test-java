package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.text.Text;

/** A default contract bundle as the contract team keeps it. */
public final class DefaultContractBundle {
    private String code;
    private String name;
    private final String entityCode;
    private String counterparty;
    private final String locale;
    private final double cost;
    private final String phone;
    private final double threshold;
    private int endsAt;
    private final double rate;
    private final String source;
    private DefaultContractBundleStatus status;

    public DefaultContractBundle(
            String code,
            String name,
            String entityCode,
            String counterparty,
            String locale,
            double cost,
            String phone,
            double threshold,
            int endsAt,
            double rate,
            String source,
            DefaultContractBundleStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.counterparty = counterparty;
        this.locale = locale;
        this.cost = cost;
        this.phone = phone;
        this.threshold = threshold;
        this.endsAt = endsAt;
        this.rate = rate;
        this.source = source;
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

    public String getEntityCode() {
        return entityCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getLocale() {
        return locale;
    }

    public double getCost() {
        return cost;
    }

    public String getPhone() {
        return phone;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRate() {
        return rate;
    }

    public String getSource() {
        return source;
    }

    public DefaultContractBundleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultContractBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultContractBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == DefaultContractBundleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultContractBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default contract bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedVolume() {
        return Math.round((rate - threshold) * 100.0) / 100.0;
    }

    public DefaultContractBundle copy() {
        return new DefaultContractBundle(
                code,
                name,
                entityCode,
                counterparty,
                locale,
                cost,
                phone,
                threshold,
                endsAt,
                rate,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
