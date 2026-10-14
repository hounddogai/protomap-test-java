package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a contract notice and its current status. */
public final class ContractNotice {
    private final String code;
    private String name;
    private String counterparty;
    private final double ratio;
    private String externalRef;
    private ContractNoticeStatus status;

    public ContractNotice(
            String code,
            String name,
            String counterparty,
            double ratio,
            String externalRef,
            ContractNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.ratio = ratio;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getRatio() {
        return ratio;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public ContractNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ContractNoticeStatus status) {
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

    public boolean canMoveTo(ContractNoticeStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ContractNoticeStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(ContractNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "contract notice", code);
    }

    public double measuredValue() {
        return ratio;
    }

    public ContractNotice copy() {
        return new ContractNotice(code, name, counterparty, ratio, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
