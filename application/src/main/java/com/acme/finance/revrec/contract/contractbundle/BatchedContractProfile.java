package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.text.Text;

/** The record of a batched contract profile and its current status. */
public final class BatchedContractProfile {
    private final String code;
    private final String name;
    private final String channel;
    private final String country;
    private final double maximum;
    private final double discount;
    private final String glAccount;
    private final String unit;
    private final String phone;
    private final String summary;
    private BatchedContractProfileStatus status;

    public BatchedContractProfile(
            String code,
            String name,
            String channel,
            String country,
            double maximum,
            double discount,
            String glAccount,
            String unit,
            String phone,
            String summary,
            BatchedContractProfileStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.country = country;
        this.maximum = maximum;
        this.discount = discount;
        this.glAccount = glAccount;
        this.unit = unit;
        this.phone = phone;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public String getCountry() {
        return country;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getDiscount() {
        return discount;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getUnit() {
        return unit;
    }

    public String getPhone() {
        return phone;
    }

    public String getSummary() {
        return summary;
    }

    public BatchedContractProfileStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedContractProfileStatus status) {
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

    public boolean canMoveTo(BatchedContractProfileStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == BatchedContractProfileStatus.READY || next == BatchedContractProfileStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BatchedContractProfileStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedContractProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched contract profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched contract profile", code);
    }

    public double projectedExposure() {
        return Math.round(discount * maximum * 100.0) / 100.0;
    }

    public BatchedContractProfile copy() {
        return new BatchedContractProfile(
                code,
                name,
                channel,
                country,
                maximum,
                discount,
                glAccount,
                unit,
                phone,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
