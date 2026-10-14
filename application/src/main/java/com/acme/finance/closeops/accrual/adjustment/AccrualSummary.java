package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;

/** A accrual summary as the accrual team keeps it. */
public final class AccrualSummary {
    private String code;
    private String name;
    private final int sequence;
    private String ownerId;
    private int tenorDays;
    private String phone;
    private final double ratio;
    private final double rate;
    private final String country;
    private AccrualSummaryStatus status;

    public AccrualSummary(
            String code,
            String name,
            int sequence,
            String ownerId,
            int tenorDays,
            String phone,
            double ratio,
            double rate,
            String country,
            AccrualSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.ownerId = ownerId;
        this.tenorDays = tenorDays;
        this.phone = phone;
        this.ratio = ratio;
        this.rate = rate;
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

    public int getSequence() {
        return sequence;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getRatio() {
        return ratio;
    }

    public double getRate() {
        return rate;
    }

    public String getCountry() {
        return country;
    }

    public AccrualSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualSummaryStatus status) {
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

    public boolean canMoveTo(AccrualSummaryStatus next) {
        switch (status) {
            case NEW -> {
                return next == AccrualSummaryStatus.QUEUED || next == AccrualSummaryStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AccrualSummaryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AccrualSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "accrual summary", code);
    }

    public double weightedTotal() {
        return Math.round(((double) sequence - rate) * 100.0) / 100.0;
    }

    public AccrualSummary copy() {
        return new AccrualSummary(code, name, sequence, ownerId, tenorDays, phone, ratio, rate, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
