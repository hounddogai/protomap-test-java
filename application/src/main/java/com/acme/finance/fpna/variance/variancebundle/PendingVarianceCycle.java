package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.text.Text;

/** A pending variance cycle. Its code is unique within a tenant. */
public final class PendingVarianceCycle {
    private String code;
    private final String title;
    private String phone;
    private double minimum;
    private double taxRate;
    private int endsAt;
    private PendingVarianceCycleStatus status;

    public PendingVarianceCycle(
            String code,
            String title,
            String phone,
            double minimum,
            double taxRate,
            int endsAt,
            PendingVarianceCycleStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.minimum = minimum;
        this.taxRate = taxRate;
        this.endsAt = endsAt;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public PendingVarianceCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PendingVarianceCycleStatus status) {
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

    public boolean canMoveTo(PendingVarianceCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PendingVarianceCycleStatus.GRANTED || next == PendingVarianceCycleStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PendingVarianceCycleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingVarianceCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending variance cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(taxRate * (double) endsAt * 100.0) / 100.0;
    }

    public PendingVarianceCycle copy() {
        return new PendingVarianceCycle(code, title, phone, minimum, taxRate, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
