package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.text.Text;

/** One primary contract request, with what the planners need to act on it. */
public final class PrimaryContractRequest {
    private final String code;
    private String name;
    private String summary;
    private final String source;
    private final double principal;
    private PrimaryContractRequestStatus status;

    public PrimaryContractRequest(
            String code,
            String name,
            String summary,
            String source,
            double principal,
            PrimaryContractRequestStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.source = source;
        this.principal = principal;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSource() {
        return source;
    }

    public double getPrincipal() {
        return principal;
    }

    public PrimaryContractRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryContractRequestStatus status) {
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

    public boolean canMoveTo(PrimaryContractRequestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PrimaryContractRequestStatus.READY || next == PrimaryContractRequestStatus.DRAINING;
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryContractRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary contract request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return principal;
    }

    public PrimaryContractRequest copy() {
        return new PrimaryContractRequest(code, name, summary, source, principal, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
