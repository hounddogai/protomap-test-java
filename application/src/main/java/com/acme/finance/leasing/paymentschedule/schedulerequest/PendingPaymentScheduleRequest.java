package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One pending payment schedule request, with what the planners need to act on it. */
public final class PendingPaymentScheduleRequest {
    private String code;
    private String title;
    private final double interestRate;
    private final Map<String, String> attributes;
    private String counterparty;
    private PendingPaymentScheduleRequestStatus status;

    public PendingPaymentScheduleRequest(
            String code,
            String title,
            double interestRate,
            Map<String, String> attributes,
            String counterparty,
            PendingPaymentScheduleRequestStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.attributes = attributes;
        this.counterparty = counterparty;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public PendingPaymentScheduleRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPaymentScheduleRequestStatus status) {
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

    public boolean canMoveTo(PendingPaymentScheduleRequestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PendingPaymentScheduleRequestStatus.GRANTED || next == PendingPaymentScheduleRequestStatus.REVOKED;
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

    public void moveTo(PendingPaymentScheduleRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending payment schedule request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return interestRate;
    }

    public PendingPaymentScheduleRequest copy() {
        return new PendingPaymentScheduleRequest(code, title, interestRate, attributes, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
