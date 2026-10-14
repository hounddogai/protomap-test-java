package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.text.Text;

/** A batched payment schedule batch as the payment schedule team keeps it. */
public final class BatchedPaymentScheduleBatch {
    private String code;
    private final String name;
    private final int graceDays;
    private int startsAt;
    private final int updatedAt;
    private final boolean active;
    private final int durationMinutes;
    private final int endsAt;
    private final double cost;
    private String phone;
    private BatchedPaymentScheduleBatchStatus status;

    public BatchedPaymentScheduleBatch(
            String code,
            String name,
            int graceDays,
            int startsAt,
            int updatedAt,
            boolean active,
            int durationMinutes,
            int endsAt,
            double cost,
            String phone,
            BatchedPaymentScheduleBatchStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.startsAt = startsAt;
        this.updatedAt = updatedAt;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.endsAt = endsAt;
        this.cost = cost;
        this.phone = phone;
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

    public int getGraceDays() {
        return graceDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public boolean isActive() {
        return active;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public double getCost() {
        return cost;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public BatchedPaymentScheduleBatchStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPaymentScheduleBatchStatus status) {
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

    public boolean canMoveTo(BatchedPaymentScheduleBatchStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == BatchedPaymentScheduleBatchStatus.FAILED;
            }
            case RUNNING -> {
                return next == BatchedPaymentScheduleBatchStatus.DONE || next == BatchedPaymentScheduleBatchStatus.FAILED;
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

    public void moveTo(BatchedPaymentScheduleBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched payment schedule batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round(cost * (double) updatedAt * 100.0) / 100.0;
    }

    public BatchedPaymentScheduleBatch copy() {
        return new BatchedPaymentScheduleBatch(
                code,
                name,
                graceDays,
                startsAt,
                updatedAt,
                active,
                durationMinutes,
                endsAt,
                cost,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
