package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.text.Text;

/** A manual nav record as the nav team keeps it. */
public final class ManualNavRecord {
    private String code;
    private final String name;
    private final String country;
    private int sequence;
    private String counterparty;
    private ManualNavRecordStatus status;

    public ManualNavRecord(
            String code,
            String name,
            String country,
            int sequence,
            String counterparty,
            ManualNavRecordStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.sequence = sequence;
        this.counterparty = counterparty;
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

    public String getCountry() {
        return country;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public ManualNavRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ManualNavRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualNavRecordStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ManualNavRecordStatus.PUBLISHED || next == ManualNavRecordStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualNavRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual nav record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public ManualNavRecord copy() {
        return new ManualNavRecord(code, name, country, sequence, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
