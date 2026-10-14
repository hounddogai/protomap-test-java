package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.text.Text;

/** A statutory return cycle as the statutory return team keeps it. */
public final class StatutoryReturnCycle {
    private final String code;
    private final String name;
    private final double maximum;
    private final String counterparty;
    private final String phone;
    private final int sequence;
    private final String costCenter;
    private StatutoryReturnCycleStatus status;

    public StatutoryReturnCycle(
            String code,
            String name,
            double maximum,
            String counterparty,
            String phone,
            int sequence,
            String costCenter,
            StatutoryReturnCycleStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.phone = phone;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getPhone() {
        return phone;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public StatutoryReturnCycleStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnCycleStatus status) {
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

    public boolean canMoveTo(StatutoryReturnCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == StatutoryReturnCycleStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) sequence - maximum) * 100.0) / 100.0;
    }

    public StatutoryReturnCycle copy() {
        return new StatutoryReturnCycle(code, name, maximum, counterparty, phone, sequence, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
